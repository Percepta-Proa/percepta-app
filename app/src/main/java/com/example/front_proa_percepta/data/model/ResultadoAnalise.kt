package com.example.front_proa_percepta.data.model

enum class EstadoPrincipal { CONFIANCA, PROFISSIONALISMO, CRIATIVIDADE, OUTRO }

enum class SituacaoDimensao { LONGE, A_CAMINHO, PERTO, ATINGIDO }

data class Metricas(
    val profissionalismo: Int?,
    val confianca: Int?,
    val criatividade: Int?,
    val versatilidade: Int?
)

data class NotasRoupa(
    val confianca: Int?,
    val profissionalismo: Int?,
    val criatividade: Int?,
    val versatilidade: Int?
)

data class NotasPostura(
    val confianca: Int?,
    val profissionalismo: Int?,
    val criatividade: Int?
)

data class Observacoes(
    val roupa: List<String>?,
    val postura: List<String>?
)

data class AjustesSugeridos(
    val roupa: List<String>?,
    val postura: List<String>?
)

data class AlternativaInvestimento(
    val descricao: String?,
    val prioridade: String?
)

data class Investimento(
    val semCusto: AlternativaInvestimento?,
    val baixoCusto: AlternativaInvestimento?
)

data class SituacaoObjetivo(
    val roupa: SituacaoDimensao?,
    val postura: SituacaoDimensao?
)

data class ResultadoAnalise(
    val id: String,
    val idUsuario: String?,
    val fotoUtilizavel: Boolean,
    val motivoSeNao: String?,
    val compatibilidadeContextoAlvo: Int?,
    val metricas: Metricas?,
    val roupa: NotasRoupa?,
    val postura: NotasPostura?,
    val observacoes: Observacoes?,
    val interpretacaoContextual: String?,
    val pontosFortes: List<String>?,
    val ajustesSugeridos: AjustesSugeridos?,
    val investimento: Investimento?,
    val estadoPrincipal: EstadoPrincipal?,
    val situacaoObjetivo: SituacaoObjetivo?
)