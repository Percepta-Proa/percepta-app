package com.example.front_proa_percepta.data.remote

import com.example.front_proa_percepta.data.model.Contexto
import com.example.front_proa_percepta.data.model.CriarUsuarioRequest
import com.example.front_proa_percepta.data.model.Objetivo
import com.example.front_proa_percepta.data.model.Usuario
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface PerceptaApi {

    @GET("objetivo")
    suspend fun listarObjetivos(): ApiResponse<List<Objetivo>>

    @GET("contexto")
    suspend fun listarContextos(): ApiResponse<List<Contexto>>

    @POST("usuarios")
    suspend fun criarUsuario(@Body corpo: CriarUsuarioRequest): ApiResponse<Usuario>


}
