package com.exemplo.cameraxdemo.dominio

data class MetricasPose(
    val posturaClassificacao: String,
    val inclinacaoOmbrosGraus: Double,
    val inclinacaoCabecaGraus: Double,
    val aberturaBracosNormalizada: Double,
    val distanciaOmbrosNormalizada: Double,
    val confiancaMedia: Float
)
