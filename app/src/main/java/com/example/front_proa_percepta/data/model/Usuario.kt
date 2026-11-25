package com.example.front_proa_percepta.data.model

data class CriarUsuarioRequest(
    val nome: String,
    val email: String,
    val idade: Int
)

data class Usuario(
    val id: String?,
    val email: String,
    val nome: String,
    val idade: Int
)
