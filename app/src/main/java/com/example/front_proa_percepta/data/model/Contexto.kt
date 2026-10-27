package com.example.front_proa_percepta.data.model

// Espelha o ContextoResponse do backend (mesmo molde do Objetivo).
data class Contexto(
    val id: String,
    val codigo: String,
    val nome: String,
    val descricao: String? = null
)