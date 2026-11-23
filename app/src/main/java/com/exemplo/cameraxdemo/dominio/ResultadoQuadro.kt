package com.exemplo.cameraxdemo.dominio

data class ResultadoQuadro(
    val tempoStampMs: Long,
    val luminanciaMedia: Double,
    val metricasPose: MetricasPose?
)
