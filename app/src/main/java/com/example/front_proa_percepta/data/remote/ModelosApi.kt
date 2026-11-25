package com.example.front_proa_percepta.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RequisicaoAnalise(
    @SerialName("modo") val modo: String,
    @SerialName("imagemBase64") val imagemBase64: String?,
    @SerialName("metricasPose") val metricasPose: DtoPose?,
    @SerialName("metricasVoz") val metricasVoz: DtoVoz?,
    @SerialName("luminanciaMedia") val luminanciaMedia: Double?
)

@Serializable
data class DtoPose(
    @SerialName("classificacao") val classificacao: String,
    @SerialName("inclinacaoOmbrosGraus") val inclinacaoOmbrosGraus: Double,
    @SerialName("inclinacaoCabecaGraus") val inclinacaoCabecaGraus: Double,
    @SerialName("aberturaBracos") val aberturaBracos: Double,
    @SerialName("distanciaOmbros") val distanciaOmbros: Double,
    @SerialName("confiancaMedia") val confiancaMedia: Float
)

@Serializable
data class DtoVoz(
    @SerialName("volumeMedioDb") val volumeMedioDb: Float,
    @SerialName("volumePicoDb") val volumePicoDb: Float,
    @SerialName("taxaSilencio") val taxaSilencio: Float,
    @SerialName("estabilidadeTom") val estabilidadeTom: Float
)

@Serializable
data class RespostaAnalise(
    @SerialName("status") val status: String = "sucesso",
    @SerialName("recomendacao") val recomendacao: String = "",
    @SerialName("resumo") val resumo: String = ""
)
