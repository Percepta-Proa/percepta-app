package com.example.front_proa_percepta.data.model

enum class EstadoPrincipal { CONFIANCA, PROFISSIONALISMO, CRIATIVIDADE }

enum class Coluna { ERETA, CURVADA, NAO_OBSERVAVEL }
enum class Ombros { ALINHADOS, CAIDOS, ASSIMETRICOS, NAO_OBSERVAVEL }
enum class Cabeca { ALINHADA, PROJETADA, INCLINADA, NAO_OBSERVAVEL }
enum class Bracos { RELAXADOS, CRUZADOS, ABERTOS, NOS_BOLSOS, OUTRO, NAO_OBSERVAVEL }
enum class NivelInvestimento { NENHUM, BAIXO, MEDIO, ALTO }

data class Metricas(
    val profissionalismoPercebido: Int?,
    val confiancaVisualPercebida: Int?,
    val criatividadeVisual: Int?,
    val versatilidade: Int?
)

data class Postura(
    val coluna: Coluna?,
    val ombros: Ombros?,
    val cabeca: Cabeca?,
    val bracos: Bracos?
)

data class PistasObservadas(
    val roupa: List<String>,
    val postura: List<String>
)

data class RecomendacaoRoupa(
    val objetivo: String,
    val opcaoAcessivel: String,
    val opcaoMaiorInvestimento: String
)

data class Recomendacoes(
    val nivelInvestimento: NivelInvestimento?,
    val roupa: List<RecomendacaoRoupa>, // ate 3
    val postura: List<String>
)

data class Resultado(
    val metricas: Metricas,
    val compatibilidade: Int?,
    val postura: Postura,
    val pistasObservadas: PistasObservadas,
    val recomendacoes: Recomendacoes,
    val feedback: String? // o prompt atual ainda nao devolve: pode vir null
)

data class ResultadoAnalise(
    val id: String,
    val resultado: Resultado,
    val estadoPrincipal: EstadoPrincipal,
    val analiseOrigemId: String?, // preenchido quando e uma reavaliacao
    val criadaEm: String
)
