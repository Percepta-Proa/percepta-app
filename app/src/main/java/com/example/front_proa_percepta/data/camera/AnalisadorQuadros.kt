package com.example.front_proa_percepta.data.camera

import android.util.Log
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.example.front_proa_percepta.domain.ProcessadorQuadro
import com.example.front_proa_percepta.domain.ResultadoQuadro

class AnalisadorQuadros(
    private val processadorQuadro: ProcessadorQuadro,
    private val aoConcluirQuadro: (ResultadoQuadro) -> Unit
) : ImageAnalysis.Analyzer {

    override fun analyze(image: ImageProxy) {
        try {
            processadorQuadro.processar(image) { resultado ->
                aoConcluirQuadro(resultado)
                image.close()
            }
        } catch (e: Exception) {
            Log.e("CameraX", "Erro ao analisar quadro de imagem: ${e.localizedMessage}", e)
            image.close()
        }
    }
}
