package com.exemplo.cameraxdemo.dados

import androidx.camera.core.ImageProxy
import com.exemplo.cameraxdemo.dominio.ProcessadorQuadro
import com.exemplo.cameraxdemo.dominio.ResultadoQuadro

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
