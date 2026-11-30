package com.example.front_proa_percepta.data.repository

import com.example.front_proa_percepta.data.model.Missao
import com.example.front_proa_percepta.data.remote.ApiClient
import com.example.front_proa_percepta.data.remote.PerceptaApi
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.remote.chamarApi

class RepositoryMissao(
    private val api: PerceptaApi = ApiClient.api
) {
    suspend fun gerarMissoes(analiseId: String): ResultadoRede<List<Missao>> =
        chamarApi { api.criarMissoes(analiseId) }
    suspend fun listarMissoes(analiseId: String): ResultadoRede<List<Missao>> =
        chamarApi { api.listarMissoes(analiseId) }
    suspend fun completarMissao(missaoId: String): ResultadoRede<List<Missao>> =
        chamarApi { api.completarMissao(missaoId) }
}
