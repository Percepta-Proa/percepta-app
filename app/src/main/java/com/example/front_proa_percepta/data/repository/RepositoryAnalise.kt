package com.example.front_proa_percepta.data.repository

import com.example.front_proa_percepta.data.model.ResultadoAnalise
import com.example.front_proa_percepta.data.remote.ApiClient
import com.example.front_proa_percepta.data.remote.PerceptaApi
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.remote.chamarApi
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

private const val USUARIO_ID_PADRAO = "6af076f75d16bd962a6ce70c"
class RepositoryAnalise(private val api: PerceptaApi = ApiClient.apiAnalise) {

    suspend fun analisar(
        fotoJpeg: ByteArray,
        objetivoId: String,
        contextoId: String,
        analiseOrigemId: String?,
        usuarioId: String = USUARIO_ID_PADRAO
    ): ResultadoRede<ResultadoAnalise> {
        val foto = MultipartBody.Part.createFormData(
            "foto",
            "foto.jpg",
            fotoJpeg.toRequestBody("image/jpeg".toMediaType())
        )
        val texto = "text/plain".toMediaType()

        return chamarApi {
            api.analisarFoto(
                foto = foto,
                idUsuario = usuarioId.toRequestBody(texto),
                objetivoId = objetivoId.toRequestBody(texto),
                contextoId = contextoId.toRequestBody(texto),
                analiseOrigemId = analiseOrigemId?.toRequestBody(texto)
            )
        }
    }

    suspend fun listarAnalises(): ResultadoRede<List<ResultadoAnalise>> =
        chamarApi { api.listarAnalises() }

    suspend fun obterAnalisePorId(id: String): ResultadoRede<ResultadoAnalise> =
        chamarApi { api.obterAnalisePorId(id) }
}