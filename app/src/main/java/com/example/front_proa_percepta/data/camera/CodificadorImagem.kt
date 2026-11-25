package com.example.front_proa_percepta.data.camera

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageFormat
import android.graphics.Rect
import android.graphics.YuvImage
import android.util.Base64
import androidx.camera.core.ImageProxy
import java.io.ByteArrayOutputStream

object CodificadorImagem {

    fun converterParaBase64(imagemProxy: ImageProxy, qualidadeJpeg: Int = 60): String? {
        val bitmap = converterParaBitmap(imagemProxy) ?: return null
        val fluxoSaida = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, qualidadeJpeg.coerceIn(10, 100), fluxoSaida)
        val bytes = fluxoSaida.toByteArray()
        return Base64.encodeToString(bytes, Base64.NO_WRAP)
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
