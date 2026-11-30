package com.example.front_proa_percepta.domain

data class MetricasPose(
    val posturaClassificacao: String,
    val inclinacaoOmbrosGraus: Double,
    val inclinacaoCabecaGraus: Double,
    val aberturaBracosNormalizada: Double,
    val distanciaOmbrosNormalizada: Double,
    val confiancaMedia: Float
)
