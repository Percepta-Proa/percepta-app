package com.example.front_proa_percepta.data.camera

import android.content.Context
import android.util.Log
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import com.example.front_proa_percepta.domain.ProcessadorQuadro
import com.example.front_proa_percepta.domain.ResultadoQuadro
import java.util.concurrent.Executors
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy

class ControladorCamera(
    private val contexto: Context
) {

    private val executorCamera = Executors.newSingleThreadExecutor()

    // Volatile permite que a variavel seja vista em todas as threads
    @Volatile
    private var capturaImagem: ImageCapture? = null

    init {
        try {
            Log.d("CameraX", "Pré-aquecendo ProcessCameraProvider...")
            ProcessCameraProvider.getInstance(contexto)
        } catch (e: Exception) {
            Log.w("CameraX", "Erro ao pré-aquecer ProcessCameraProvider", e)
        }
    }

    fun vincularCamera(
        lifecycleOwner: LifecycleOwner,
        surfaceProvider: Preview.SurfaceProvider,
        processadorQuadro: ProcessadorQuadro,
        usarFrontal: Boolean = false,
        aoAtualizarResultado: (ResultadoQuadro) -> Unit,
        aoFalhar: (Throwable) -> Unit
    ) {
        Log.d("CameraX", "Iniciando vincularCamera... Solicitando ProcessCameraProvider (usarFrontal=$usarFrontal)")
        val provedorFuturo = ProcessCameraProvider.getInstance(contexto)
        provedorFuturo.addListener({
            try {
                val provedorCamera = provedorFuturo.get()
                Log.d("CameraX", "ProcessCameraProvider obtido com sucesso. Câmeras disponíveis: ${provedorCamera.availableCameraInfos.size}")

                val seletorCamera = selecionarCameraRobustamente(provedorCamera, usarFrontal)
                Log.d("CameraX", "Câmera selecionada para bind: $seletorCamera")

                val preview = Preview.Builder().build().also {
                    it.setSurfaceProvider(surfaceProvider)
                }

                val analiseImagem = ImageAnalysis.Builder()
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                    .build()

                var primeiroQuadroRecebido = false
                val analisador = AnalisadorQuadros(processadorQuadro) { resultado ->
                    if (!primeiroQuadroRecebido) {
                        primeiroQuadroRecebido = true
                        Log.d("CameraX", "Primeiro frame de câmera recebido com sucesso! Luminância: %.1f%%".format(resultado.luminanciaMedia))
                    }
                    aoAtualizarResultado(resultado)
                }

                analiseImagem.setAnalyzer(executorCamera, analisador)

                val captura = ImageCapture.Builder()
                    .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                    .build()

                capturaImagem = null
                provedorCamera.unbindAll()
                provedorCamera.bindToLifecycle(
                    lifecycleOwner,
                    seletorCamera,
                    preview,
                    analiseImagem,
                    captura
                )
                capturaImagem = captura
                Log.d("CameraX", "Bind efetuado com sucesso (Preview + ImageAnalysis vinculados ao LifecycleOwner)")

            } catch (e: Exception) {
                Log.e("CameraX", "Erro ao vincular câmera: ${e.localizedMessage}", e)
                capturaImagem = null
                aoFalhar(e)
            }
        }, ContextCompat.getMainExecutor(contexto))
    }

    fun capturarFoto(aoConcluir: (Result<ByteArray>) -> Unit) {
        val captura = capturaImagem
        if (captura == null) {
            aoConcluir(Result.failure(IllegalStateException("A câmera ainda não está pronta")))
            return
        }

        try {
            captura.takePicture(
                executorCamera,
                object : ImageCapture.OnImageCapturedCallback() {
                    override fun onCaptureSuccess(imagem: ImageProxy) {
                        val resultado = try {
                            Result.success(CodificadorImagem.jpegReduzido(imagem))
                        } catch (e: Exception) {
                            Log.e("CameraX", "Erro ao preparar a foto: ${e.localizedMessage}", e)
                            Result.failure(e)
                        } finally {
                            imagem.close()
                        }
                        aoConcluir(resultado)
                    }

                    override fun onError(exception: ImageCaptureException) {
                        Log.e("CameraX", "Erro ao capturar a foto: ${exception.localizedMessage}", exception)
                        aoConcluir(Result.failure(exception))
                    }
                }
            )
        } catch (e: Exception) {
            Log.e("CameraX", "Erro ao iniciar a captura: ${e.localizedMessage}", e)
            aoConcluir(Result.failure(e))
        }
    }

    private fun selecionarCameraRobustamente(
        provedorCamera: ProcessCameraProvider,
        preferirFrontal: Boolean
    ): CameraSelector {
        val primeiraOpcao = if (preferirFrontal) CameraSelector.DEFAULT_FRONT_CAMERA else CameraSelector.DEFAULT_BACK_CAMERA
        val segundaOpcao = if (preferirFrontal) CameraSelector.DEFAULT_BACK_CAMERA else CameraSelector.DEFAULT_FRONT_CAMERA

        return when {
            provedorCamera.hasCamera(primeiraOpcao) -> {
                Log.d("CameraX", "Câmera solicitada (${if (preferirFrontal) "FRONT" else "BACK"}) disponível e selecionada.")
                primeiraOpcao
            }
            provedorCamera.hasCamera(segundaOpcao) -> {
                Log.d("CameraX", "Câmera alternativa (${if (preferirFrontal) "BACK" else "FRONT"}) selecionada.")
                segundaOpcao
            }
            else -> {
                val infos = provedorCamera.availableCameraInfos
                if (infos.isNotEmpty()) {
                    Log.d("CameraX", "Usando a primeira câmera disponível da lista.")
                    infos.first().cameraSelector
                } else {
                    Log.w("CameraX", "Nenhuma câmera detectada pelo provedor!")
                    primeiraOpcao
                }
            }
        }
    }

    fun desvincularCamera() {
        capturaImagem = null
        try {
            val provedorFuturo = ProcessCameraProvider.getInstance(contexto)
            if (provedorFuturo.isDone) {
                provedorFuturo.get().unbindAll()
                Log.d("CameraX", "Desvinculando câmera (unbindAll)...")
            }
        } catch (e: Exception) {
            Log.e("CameraX", "Erro ao desvincular câmera", e)
        }
    }

    fun encerrar() {
        desvincularCamera()
        executorCamera.shutdown()
    }
}
