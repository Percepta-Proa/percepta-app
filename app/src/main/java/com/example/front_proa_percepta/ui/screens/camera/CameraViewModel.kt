package com.example.front_proa_percepta.ui.screens.camera

import android.app.Application
import android.os.SystemClock
import androidx.camera.core.Preview
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.viewModelScope
import com.example.front_proa_percepta.data.camera.CapturadorVoz
import com.example.front_proa_percepta.data.camera.ControladorCamera
import com.example.front_proa_percepta.data.camera.ProcessadorQuadroCompleto
import com.example.front_proa_percepta.data.remote.ClienteAnaliseApi
import com.example.front_proa_percepta.data.remote.DtoPose
import com.example.front_proa_percepta.data.remote.DtoVoz
import com.example.front_proa_percepta.data.remote.RequisicaoAnalise
import com.example.front_proa_percepta.domain.MetricasPose
import com.example.front_proa_percepta.domain.MetricasVoz
import com.example.front_proa_percepta.domain.ModoAnalise
import android.util.Base64
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.repository.RepositoryAnalise
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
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
    private val repositoryAnalise = RepositoryAnalise()

    private var objetivoId: String? = null
    private var contextoId: String? = null
    private var analiseFlow: AnaliseFlowViewModel? = null

    private val _estadoCamera = MutableStateFlow(EstadoCamera())
    val estadoCamera: StateFlow<EstadoCamera> = _estadoCamera.asStateFlow()

    private val _estadoAnalise = MutableStateFlow<EstadoAnalise>(EstadoAnalise.Ocioso)
    val estadoAnalise: StateFlow<EstadoAnalise> = _estadoAnalise.asStateFlow()

    private var ultimoLifecycleOwner: LifecycleOwner? = null
    private var ultimoSurfaceProvider: Preview.SurfaceProvider? = null
    private var ultimaAtualizacaoVisualMs = 0L

    fun configurarFormulario(objId: String?, ctxId: String?, flow: AnaliseFlowViewModel?) {
        this.objetivoId = objId
        this.contextoId = ctxId
        this.analiseFlow = flow
    }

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

    fun capturarFoto(aoConcluir: (ByteArray) -> Unit) {
        if (_estadoCamera.value.capturandoFoto) return
        _estadoCamera.update { it.copy(capturandoFoto = true, mensagemErro = null) }

        controladorCamera.capturarFoto { resultado ->

            viewModelScope.launch {
                resultado
                    .onSuccess { bytes ->
                        _estadoCamera.update { it.copy(capturandoFoto = false) }
                        aoConcluir(bytes)
                    }
                    .onFailure {
                        _estadoCamera.update {
                            it.copy(
                                capturandoFoto = false,
                                mensagemErro = "Não foi possível tirar a foto. Tente de novo."
                            )
                        }
                    }
            }
        }
    }

    fun capturarAudioEVoz(duracaoMs: Long = 3000L) {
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
            executarAnalise(ModoAnalise.SOMENTE_VOZ)
        }
    }

    fun executarAnalise(modo: ModoAnalise) {
        viewModelScope.launch {
            val objId = objetivoId ?: "6af076f75d16bd962a6ce70c"
            val ctxId = contextoId ?: "6af076f75d16bd962a6ce70c"

            _estadoAnalise.value = EstadoAnalise.Processando

            controladorCamera.capturarFoto { resultadoFoto ->
                viewModelScope.launch {
                    val bytesFoto = resultadoFoto.getOrNull()
                    if (bytesFoto == null) {
                        _estadoAnalise.value = EstadoAnalise.Erro("Não foi possível capturar a foto. Tente novamente.")
                        return@launch
                    }

                    analiseFlow?.guardarFoto(bytesFoto)

                    when (val resultadoRede = repositoryAnalise.analisar(bytesFoto, objId, ctxId, null)) {
                        is ResultadoRede.Falha -> {
                            _estadoAnalise.value = EstadoAnalise.Erro(resultadoRede.erro.mensagem)
                        }
                        is ResultadoRede.Sucesso -> {
                            _estadoAnalise.value = EstadoAnalise.Sucesso(resultadoRede.dado)
                        }
                    }
                }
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