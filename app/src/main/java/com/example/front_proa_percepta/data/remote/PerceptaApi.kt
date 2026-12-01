package com.example.front_proa_percepta.data.remote

import com.example.front_proa_percepta.data.model.Contexto
import com.example.front_proa_percepta.data.model.CriarUsuarioRequest
import com.example.front_proa_percepta.data.model.Missao
import com.example.front_proa_percepta.data.model.Objetivo
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import com.example.front_proa_percepta.data.model.Usuario
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path

interface PerceptaApi {
    @GET("objetivo")
    suspend fun listarObjetivos(): ApiResponse<List<Objetivo>>
    @GET("contexto")
    suspend fun listarContextos(): ApiResponse<List<Contexto>>
    @POST("usuarios")
    suspend fun criarUsuario(@Body corpo: CriarUsuarioRequest): ApiResponse<Usuario>
    @Multipart
    @POST("analise")
    suspend fun analisarFoto(
        @Part foto: MultipartBody.Part,
        @Part("idUsuario") idUsuario: RequestBody,
        @Part("objetivoId") objetivoId: RequestBody,
        @Part("contextoId") contextoId: RequestBody,
        @Part("analiseOrigemId") analiseOrigemId: RequestBody?
    ): ApiResponse<ResultadoAnalise>
    @POST("missoes/gerar/{analiseId}")
    suspend fun criarMissoes(
        @Path("analiseId") analiseId: String
    ): ApiResponse<List<Missao>>
    @GET("missoes/{analiseId}")
    suspend fun listarMissoes(
        @Path("analiseId") analiseId: String
    ) : ApiResponse<List<Missao>>
    @PATCH("missoes/{missaoId}/concluir")
    suspend fun completarMissao(
        @Path("missaoId") missaoId: String
    ): ApiResponse<List<Missao>>

    @GET("analise")
    suspend fun listarAnalises(): ApiResponse<List<ResultadoAnalise>>

    @GET("analise/id/{id}")
    suspend fun obterAnalisePorId(
        @Path("id") id: String
    ): ApiResponse<ResultadoAnalise>
}