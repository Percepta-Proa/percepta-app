package com.example.front_proa_percepta.data.model

// Espelha o ObjetivoResponse do backend.
data class Objetivo(
    val id: String,
    val codigo: String,
    val nome: String,
    val descricao: String? = null
)