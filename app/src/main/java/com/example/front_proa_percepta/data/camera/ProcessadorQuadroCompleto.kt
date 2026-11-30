package com.example.front_proa_percepta.data.camera

import androidx.camera.core.ImageProxy
import com.example.front_proa_percepta.domain.ProcessadorQuadro
import com.example.front_proa_percepta.domain.ResultadoQuadro

class ProcessadorQuadroCompleto(
    private val processadorLuminancia: ProcessadorLuminancia = ProcessadorLuminancia(),
    private val processadorPose: ProcessadorPose = ProcessadorPose()
) : ProcessadorQuadro {

    override fun processar(imagemProxy: ImageProxy, aoConcluir: (ResultadoQuadro) -> Unit) {
        val luminanciaMedia = processadorLuminancia.calcularLuminanciaMedia(imagemProxy)

        processadorPose.processar(imagemProxy) { metricasPose ->
            val resultado = ResultadoQuadro(
                tempoStampMs = System.currentTimeMillis(),
                luminanciaMedia = luminanciaMedia,
                metricasPose = metricasPose
            )
            aoConcluir(resultado)
        }
    }

    fun encerrar() {
        processadorPose.encerrar()
    }
}
