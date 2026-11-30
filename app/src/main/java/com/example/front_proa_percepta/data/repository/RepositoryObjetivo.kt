package com.example.front_proa_percepta.data.repository

import com.example.front_proa_percepta.data.model.Objetivo
import com.example.front_proa_percepta.data.remote.ApiClient
import com.example.front_proa_percepta.data.remote.PerceptaApi
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.remote.chamarApi

class RepositoryObjetivo(private val api: PerceptaApi = ApiClient.api) {
    suspend fun listarObjetivos(): ResultadoRede<List<Objetivo>> =
        chamarApi { api.listarObjetivos() }
}
