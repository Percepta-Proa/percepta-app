package com.example.front_proa_percepta.domain

data class ResultadoAnalise(
    val status: String,
    val recomendacao: String,
    val resumo: String,
    val pose: MetricasPose?,
    val voz: MetricasVoz?,
    val luminanciaMedia: Double?,
    val payloadJsonBruto: String?
)
