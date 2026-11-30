package com.example.front_proa_percepta.data.camera

import androidx.camera.core.ImageProxy

class ProcessadorLuminancia {

    fun calcularLuminanciaMedia(imagemProxy: ImageProxy): Double {
        val planoY = imagemProxy.planes.firstOrNull() ?: return 0.0
        val buffer = planoY.buffer.duplicate()
        val inicioBuffer = buffer.position()
        val limiteBuffer = buffer.limit()
        val passoHorizontal = (imagemProxy.width / 120).coerceAtLeast(1)
        val passoVertical = (imagemProxy.height / 90).coerceAtLeast(1)
        val rowStride = planoY.rowStride
        val pixelStride = planoY.pixelStride

        var somaLuminancia = 0L
        var amostras = 0
        for (y in 0 until imagemProxy.height step passoVertical) {
            for (x in 0 until imagemProxy.width step passoHorizontal) {
                val indice = inicioBuffer + y * rowStride + x * pixelStride
                if (indice < limiteBuffer) {
                    somaLuminancia += buffer.get(indice).toInt() and 0xFF
                    amostras++
                }
            }
        }

        if (amostras == 0) return 0.0

        val mediaByte = somaLuminancia.toDouble() / amostras
        return (mediaByte / 255.0) * 100.0
    }
}
