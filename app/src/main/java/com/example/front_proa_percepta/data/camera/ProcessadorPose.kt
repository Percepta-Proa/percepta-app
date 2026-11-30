package com.example.front_proa_percepta.data.camera

import android.util.Log
import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageProxy
import com.example.front_proa_percepta.domain.CalculadoraPose
import com.example.front_proa_percepta.domain.MetricasPose
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.pose.PoseDetection
import com.google.mlkit.vision.pose.defaults.PoseDetectorOptions

class ProcessadorPose {

    private val opcoes = PoseDetectorOptions.Builder()
        .setDetectorMode(PoseDetectorOptions.STREAM_MODE)
        .build()

    private val detector = PoseDetection.getClient(opcoes)

    @OptIn(ExperimentalGetImage::class)
    fun processar(imagemProxy: ImageProxy, aoConcluir: (MetricasPose?) -> Unit) {
        val imagemMedia = imagemProxy.image
        if (imagemMedia == null) {
            aoConcluir(null)
            return
        }

        try {
            val inputImage = InputImage.fromMediaImage(
                imagemMedia,
                imagemProxy.imageInfo.rotationDegrees
            )

            detector.process(inputImage)
                .addOnSuccessListener { pose ->
                    val metricas = CalculadoraPose.calcular(
                        pose,
                        imagemProxy.width,
                        imagemProxy.height
                    )
                    aoConcluir(metricas)
                }
                .addOnFailureListener { e ->
                    Log.w("CameraX", "Pose detection falhou: ${e.localizedMessage}")
                    aoConcluir(null)
                }
        } catch (e: Exception) {
            Log.e("CameraX", "Erro ao criar InputImage para MLKit: ${e.localizedMessage}", e)
            aoConcluir(null)
        }
    }

    fun encerrar() {
        try {
            detector.close()
        } catch (e: Exception) {
            Log.e("CameraX", "Erro ao encerrar detector de pose", e)
        }
    }
}
