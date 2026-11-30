package com.example.front_proa_percepta.ui.screens.camera

import com.example.front_proa_percepta.domain.MetricasPose
import com.example.front_proa_percepta.domain.MetricasVoz

data class EstadoCamera(
    val temPermissaoCamera: Boolean = false,
    val temPermissaoAudio: Boolean = false,
    val luminanciaAtual: Double = 0.0,
    val metricasPoseAtuais: MetricasPose? = null,
    val metricasVozAtuais: MetricasVoz? = null,
    val capturandoFoto: Boolean = false,
    val gravandoAudio: Boolean = false,
    val usandoCameraFrontal: Boolean = false,
    val mensagemErro: String? = null
)
