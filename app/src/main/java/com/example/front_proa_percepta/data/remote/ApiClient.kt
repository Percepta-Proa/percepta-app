package com.example.front_proa_percepta.data.remote

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {
    private const val BASE_URL = "http://surprising-zulema-percepta.apps.mistral.run/api/"

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .writeTimeout(10, TimeUnit.SECONDS)
        .build()

    private val okHttpClientAnalise = okHttpClient.newBuilder()
        .writeTimeout(30, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .build()

    private fun criarApi(cliente: OkHttpClient): PerceptaApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(cliente)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(PerceptaApi::class.java)

    val api: PerceptaApi = criarApi(okHttpClient)

    val apiAnalise: PerceptaApi = criarApi(okHttpClientAnalise)
}