package com.example.front_proa_percepta.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    // No emulador, 10.0.2.2 e o localhost do seu computador.
    // Em celular fisico, troque pelo IP do computador na rede (ex.: http://192.168.0.10:8080/).
    private const val BASE_URL = "http://10.0.2.2:8080/"

    // Chamada da API (backend)
    val api: PerceptaApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(PerceptaApi::class.java)
}
