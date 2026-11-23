package com.exemplo.cameraxdemo.dominio

data class ResultadoAnalise(
    val status: String,
    val recomendacao: String,
    val resumo: String,
    val pose: MetricasPose?,
    val voz: MetricasVoz?,
    val luminanciaMedia: Double?,
    val payloadJsonBruto: String?
)
