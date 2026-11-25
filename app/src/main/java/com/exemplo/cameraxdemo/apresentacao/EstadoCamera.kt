package com.exemplo.cameraxdemo.apresentacao

import com.exemplo.cameraxdemo.dominio.MetricasPose
import com.exemplo.cameraxdemo.dominio.MetricasVoz

data class EstadoCamera(
    val temPermissaoCamera: Boolean = false,
    val temPermissaoAudio: Boolean = false,
    val luminanciaAtual: Double = 0.0,
    val metricasPoseAtuais: MetricasPose? = null,
    val metricasVozAtuais: MetricasVoz? = null,
    val gravandoAudio: Boolean = false,
    val usandoCameraFrontal: Boolean = false,
    val mensagemErro: String? = null
)
