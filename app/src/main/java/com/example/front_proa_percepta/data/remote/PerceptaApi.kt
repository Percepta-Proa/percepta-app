package com.example.front_proa_percepta.data.remote

import com.example.front_proa_percepta.data.model.Contexto
import com.example.front_proa_percepta.data.model.Objetivo
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path

// Todas as portas do backend ficam AQUI, para ninguem criar a sua propria.
// Para adicionar uma porta nova, avise no grupo: este arquivo e o que mais gera conflito.
interface PerceptaApi {

    @GET("objetivos")
    suspend fun listarObjetivos(): List<Objetivo>

    @GET("contextos")
    suspend fun listarContextos(): List<Contexto>

    // Formulario da analise (multipart). Os nomes das partes precisam bater com o back.
    @Multipart
    @POST("analises")
    suspend fun enviarAnalise(
        @Part("objetivoId") objetivoId: RequestBody,
        @Part("contextoId") contextoId: RequestBody,
        @Part foto: MultipartBody.Part,
        // So na reavaliacao: id da analise anterior. Quando for null, o Retrofit nao envia a parte.
        @Part("analiseOrigemId") analiseOrigemId: RequestBody? = null
    ): ResultadoAnalise

    // Usado pelo Reavaliar. PROPOSTA: confirmar o caminho com o back.
    @GET("analises/{id}")
    suspend fun buscarAnalise(@Path("id") id: String): ResultadoAnalise

    @DELETE("analises/{id}")
    suspend fun excluirAnalise(@Path("id") id: String)
}
