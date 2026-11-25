package com.example.front_proa_percepta.domain

data class ResultadoQuadro(
    val tempoStampMs: Long,
    val luminanciaMedia: Double,
    val metricasPose: MetricasPose?
)
