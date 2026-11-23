package com.exemplo.cameraxdemo.dominio

import androidx.camera.core.ImageProxy

interface ProcessadorQuadro {
    fun processar(imagemProxy: ImageProxy, aoConcluir: (ResultadoQuadro) -> Unit)
}
