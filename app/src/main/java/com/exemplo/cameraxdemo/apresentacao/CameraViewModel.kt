package com.exemplo.cameraxdemo.apresentacao

import android.app.Application
import android.os.SystemClock
import androidx.camera.core.Preview
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.viewModelScope
import com.exemplo.cameraxdemo.dados.CapturadorVoz
import com.exemplo.cameraxdemo.dados.ClienteAnaliseApi
import com.exemplo.cameraxdemo.dados.ControladorCamera
import com.exemplo.cameraxdemo.dados.DtoPose
import com.exemplo.cameraxdemo.dados.DtoVoz
import com.exemplo.cameraxdemo.dados.ProcessadorQuadroCompleto
import com.exemplo.cameraxdemo.dados.RequisicaoAnalise
import com.exemplo.cameraxdemo.dominio.MetricasPose
import com.exemplo.cameraxdemo.dominio.MetricasVoz
import com.exemplo.cameraxdemo.dominio.ModoAnalise
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CameraViewModel(
    aplicacao: Application
) : AndroidViewModel(aplicacao) {

    private val controladorCamera = ControladorCamera(aplicacao.applicationContext)
    private val processadorQuadro = ProcessadorQuadroCompleto()
    private val capturadorVoz = CapturadorVoz()
    private val clienteApi = ClienteAnaliseApi()

    private val _estadoCamera = MutableStateFlow(EstadoCamera())
    val estadoCamera: StateFlow<EstadoCamera> = _estadoCamera.asStateFlow()

    private val _estadoAnalise = MutableStateFlow<EstadoAnalise>(EstadoAnalise.Ocioso)
    val estadoAnalise: StateFlow<EstadoAnalise> = _estadoAnalise.asStateFlow()

    private var ultimoLifecycleOwner: LifecycleOwner? = null
    private var ultimoSurfaceProvider: Preview.SurfaceProvider? = null
    private var ultimaAtualizacaoVisualMs = 0L

    fun atualizarPermissaoCamera(concedida: Boolean) {
        _estadoCamera.update { it.copy(temPermissaoCamera = concedida) }
    }

    fun atualizarPermissaoAudio(concedida: Boolean) {
        _estadoCamera.update { it.copy(temPermissaoAudio = concedida) }
    }

    fun inicializarCamera(lifecycleOwner: LifecycleOwner, surfaceProvider: Preview.SurfaceProvider) {
        ultimoLifecycleOwner = lifecycleOwner
        ultimoSurfaceProvider = surfaceProvider

        controladorCamera.vincularCamera(
            lifecycleOwner = lifecycleOwner,
            surfaceProvider = surfaceProvider,
            processadorQuadro = processadorQuadro,
            usarFrontal = _estadoCamera.value.usandoCameraFrontal,
            aoAtualizarResultado = { resultadoQuadro ->
                val agoraMs = SystemClock.elapsedRealtime()
                if (agoraMs - ultimaAtualizacaoVisualMs >= INTERVALO_ATUALIZACAO_VISUAL_MS) {
                    ultimaAtualizacaoVisualMs = agoraMs
                    _estadoCamera.update {
                        it.copy(
                            luminanciaAtual = resultadoQuadro.luminanciaMedia,
                            metricasPoseAtuais = resultadoQuadro.metricasPose
                        )
                    }
                }
            },
            aoFalhar = { erro ->
                _estadoCamera.update {
                    it.copy(mensagemErro = "Falha na câmera: ${erro.localizedMessage}")
                }
            }
        )
    }

    fun alternarCamera() {
        val novaFrontal = !_estadoCamera.value.usandoCameraFrontal
        _estadoCamera.update { it.copy(usandoCameraFrontal = novaFrontal) }

        val owner = ultimoLifecycleOwner
        val surface = ultimoSurfaceProvider
        if (owner != null && surface != null) {
            inicializarCamera(owner, surface)
        }
    }

    fun capturarAudioEVoz(duracaoMs: Long = 3000L, aoConcluir: ((MetricasVoz) -> Unit)? = null) {
        if (!_estadoCamera.value.temPermissaoAudio) {
            _estadoCamera.update { it.copy(mensagemErro = "Permissão de áudio não concedida.") }
            return
        }

        _estadoCamera.update { it.copy(gravandoAudio = true) }
        capturadorVoz.iniciarCaptura(viewModelScope, duracaoMs) { metricasVoz ->
            _estadoCamera.update {
                it.copy(
                    gravandoAudio = false,
                    metricasVozAtuais = metricasVoz
                )
            }
            aoConcluir?.invoke(metricasVoz)
        }
    }

    fun executarAnalise(modo: ModoAnalise) {
        viewModelScope.launch {
            _estadoAnalise.value = EstadoAnalise.Processando

            val cameraAtual = _estadoCamera.value
            val dtoPose = cameraAtual.metricasPoseAtuais?.paraDto()
            val dtoVoz = cameraAtual.metricasVozAtuais?.paraDto()

            val requisicao = RequisicaoAnalise(
                modo = modo.name.lowercase(),
                imagemBase64 = null,
                metricasPose = dtoPose,
                metricasVoz = dtoVoz,
                luminanciaMedia = cameraAtual.luminanciaAtual
            )

            val resultado = clienteApi.enviarAnalise(requisicao)
            if (resultado.status.startsWith("erro")) {
                _estadoAnalise.value = EstadoAnalise.Erro(resultado.recomendacao)
            } else {
                _estadoAnalise.value = EstadoAnalise.Sucesso(resultado)
            }
        }
    }

    fun limparEstadoAnalise() {
        _estadoAnalise.value = EstadoAnalise.Ocioso
    }

    override fun onCleared() {
        super.onCleared()
        controladorCamera.encerrar()
        processadorQuadro.encerrar()
        capturadorVoz.pararCaptura()
    }

    private fun MetricasPose.paraDto() = DtoPose(
        classificacao = posturaClassificacao,
        inclinacaoOmbrosGraus = inclinacaoOmbrosGraus,
        inclinacaoCabecaGraus = inclinacaoCabecaGraus,
        aberturaBracos = aberturaBracosNormalizada,
        distanciaOmbros = distanciaOmbrosNormalizada,
        confiancaMedia = confiancaMedia
    )

    private fun MetricasVoz.paraDto() = DtoVoz(
        volumeMedioDb = volumeMedioDb,
        volumePicoDb = volumePicoDb,
        taxaSilencio = taxaSilencio,
        estabilidadeTom = estabilidadeTom
    )

    private companion object {
        const val INTERVALO_ATUALIZACAO_VISUAL_MS = 250L
    }
}

//update @nyxaev 12/11