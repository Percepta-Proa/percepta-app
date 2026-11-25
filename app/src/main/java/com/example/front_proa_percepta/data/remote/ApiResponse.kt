package com.example.front_proa_percepta.data.remote

data class ApiResponse<T>(
    val status: String? = null,
    val message: String? = null,
    val data: T? = null
)
