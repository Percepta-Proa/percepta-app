package com.example.front_proa_percepta.domain

import androidx.camera.core.ImageProxy

interface ProcessadorQuadro {
    fun processar(imagemProxy: ImageProxy, aoConcluir: (ResultadoQuadro) -> Unit)
}
