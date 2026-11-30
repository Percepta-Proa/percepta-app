package com.example.front_proa_percepta.data.remote

enum class TipoErro {
    SEM_CONEXAO,
    TEMPO_ESGOTADO,
    VALIDACAO,
    NAO_ENCONTRADO,
    CONFLITO,
    FOTO_GRANDE,
    FOTO_FORMATO,
    FOTO_INUTILIZAVEL,
    IA_OCUPADA,
    INDISPONIVEL,
    SERVIDOR,
    DESCONHECIDO
}

data class ErroApi(
    val tipo: TipoErro,
    val mensagem: String,
    val codigoHttp: Int? = null,
    val detalhes: List<String> = emptyList()
)

data class ErroCorpo(
    val status: String? = null,
    val message: String? = null,
    val errors: List<String>? = null
)
val ErroApi.ehInesperado: Boolean
    get() = tipo == TipoErro.SERVIDOR ||
            tipo == TipoErro.DESCONHECIDO ||
            tipo == TipoErro.INDISPONIVEL
