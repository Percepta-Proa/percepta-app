package com.example.front_proa_percepta.data.model

// Uma missao e uma acao pratica e pequena sugerida a partir do resultado da analise.
// Por enquanto as missoes sao geradas localmente (Fake) pelo MissoesViewModel.
data class Missao(
    val id: String,
    val titulo: String,
    val descricao: String,
    val orientacao: String, // orientacao pratica: o que fazer, de forma concreta
    val concluida: Boolean = false
)
