package com.example.front_proa_percepta.data.camera

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageFormat
import android.graphics.Matrix
import android.graphics.Rect
import android.graphics.YuvImage
import android.util.Base64
import androidx.camera.core.ImageProxy
import java.io.ByteArrayOutputStream

object CodificadorImagem {

    private const val LIMITE_BYTES = 4_500_000

    fun converterParaBase64(imagemProxy: ImageProxy, qualidadeJpeg: Int = 60): String? {
        val bitmap = converterParaBitmap(imagemProxy) ?: return null
        val fluxoSaida = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, qualidadeJpeg.coerceIn(10, 100), fluxoSaida)
        val bytes = fluxoSaida.toByteArray()
        return Base64.encodeToString(bytes, Base64.NO_WRAP)
    }

    fun jpegReduzido(
        imagemProxy: ImageProxy,
        ladoMaximoPx: Int = 1280,
        qualidadeJpeg: Int = 80
    ): ByteArray {
        val buffer = imagemProxy.planes[0].buffer
        val original = ByteArray(buffer.remaining())
        buffer.get(original)

        val limites = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(original, 0, original.size, limites)
        var amostragem = 1
        while (maxOf(limites.outWidth, limites.outHeight) / (amostragem * 2) >= ladoMaximoPx) {
            amostragem *= 2
        }

           val decodificado = BitmapFactory.decodeByteArray(
            original,
            0,
            original.size,
            BitmapFactory.Options().apply { inSampleSize = amostragem }
        ) ?: throw IllegalStateException("Não foi possível ler a foto capturada")

        val matriz = Matrix().apply {
            postRotate(imagemProxy.imageInfo.rotationDegrees.toFloat())
            val maiorLado = maxOf(decodificado.width, decodificado.height)
            if (maiorLado > ladoMaximoPx) {
                val escala = ladoMaximoPx.toFloat() / maiorLado
                postScale(escala, escala)
            }
        }
        val ajustado = Bitmap.createBitmap(
            decodificado, 0, 0, decodificado.width, decodificado.height, matriz, true
        )
        if (ajustado !== decodificado) decodificado.recycle()

        var qualidade = qualidadeJpeg.coerceIn(30, 100)
        var bytes: ByteArray
        do {
            val saida = ByteArrayOutputStream()
            ajustado.compress(Bitmap.CompressFormat.JPEG, qualidade, saida)
            bytes = saida.toByteArray()
            qualidade -= 10
        } while (bytes.size > LIMITE_BYTES && qualidade >= 30)

        ajustado.recycle()
        return bytes
    }

    fun converterParaBitmap(imagemProxy: ImageProxy): Bitmap? {
        val yBuffer = imagemProxy.planes[0].buffer
        val uBuffer = imagemProxy.planes[1].buffer
        val vBuffer = imagemProxy.planes[2].buffer

        val ySize = yBuffer.remaining()
        val uSize = uBuffer.remaining()
        val vSize = vBuffer.remaining()

        val nv21 = ByteArray(ySize + uSize + vSize)
        yBuffer.get(nv21, 0, ySize)
        vBuffer.get(nv21, ySize, vSize)
        uBuffer.get(nv21, ySize + vSize, uSize)

        val yuvImage = YuvImage(nv21, ImageFormat.NV21, imagemProxy.width, imagemProxy.height, null)
        val out = ByteArrayOutputStream()
        yuvImage.compressToJpeg(Rect(0, 0, imagemProxy.width, imagemProxy.height), 100, out)
        val imageBytes = out.toByteArray()
        return BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.size)
    }
}
