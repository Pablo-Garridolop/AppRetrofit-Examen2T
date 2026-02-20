package com.example.appretrofit.network

import com.example.appretrofit.model.ApiResponse
import retrofit2.http.GET

interface ApiService {
    @GET("api/products")
    suspend fun getProducts(): ApiResponse
}