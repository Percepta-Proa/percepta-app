package com.example.front_proa_percepta.data.model

import java.util.UUID
data class Missao(
    val id: String = UUID.randomUUID().toString(),
    val analiseId: String = "",
    val titulo: String,
    val descricao: String,
    val orientacaoPratica: String,
    val estado: EstadoMissao = EstadoMissao.PENDENTE,
    val concluida: Boolean = false,
    val concluidaEm: String? = null
)

enum class EstadoMissao {
    PENDENTE,
    EM_ANDAMENTO,
    CONCLUIDA
}