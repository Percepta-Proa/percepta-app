package com.example.front_proa_percepta.data.camera

import androidx.camera.core.ImageProxy

class ProcessadorLuminancia {

    fun calcularLuminanciaMedia(imagemProxy: ImageProxy): Double {
        val planoY = imagemProxy.planes.firstOrNull() ?: return 0.0
        val buffer = planoY.buffer.duplicate()
        val bytes = ByteArray(buffer.remaining())
        buffer.get(bytes)

        if (bytes.isEmpty()) return 0.0

        var somaLuminancia = 0L
        for (byte in bytes) {
            somaLuminancia += (byte.toInt() and 0xFF)
        }

        val mediaByte = somaLuminancia.toDouble() / bytes.size.toDouble()
        // Retorna a porcentagem de luminância (0.0% a 100.0%)
        return (mediaByte / 255.0) * 100.0
    }
}
