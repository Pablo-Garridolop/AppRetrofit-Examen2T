package com.example.appretrofit.repository

import com.example.appretrofit.model.Product
import com.example.appretrofit.network.RetrofitClient

//Intenta conectar con la api y si falla gestiona el error.
class ProductRepository {
    suspend fun getProducts(): List<Product> {
        return try {
            val response = RetrofitClient.apiService.getProducts()
            response.results
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}