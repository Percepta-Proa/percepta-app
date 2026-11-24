package com.example.front_proa_percepta.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private const val BASE_URL = "http://surprising-zulema-percepta.apps.mistral.run/api/"

    val api: PerceptaApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(PerceptaApi::class.java)
}
