package com.example.front_proa_percepta.data.repository
import com.example.front_proa_percepta.data.model.Contexto
import com.example.front_proa_percepta.data.remote.ApiClient
import com.example.front_proa_percepta.data.remote.PerceptaApi
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.remote.chamarApi

class RepositoryContexto(private val api: PerceptaApi = ApiClient.api){
    suspend fun listar_contexto(): ResultadoRede<List<Contexto>> =
        chamarApi { api.listarContextos() }
}