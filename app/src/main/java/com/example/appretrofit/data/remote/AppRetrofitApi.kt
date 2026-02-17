package com.example.appretrofit.data.remote

import com.example.appretrofit.data.model.ApiResponse
import retrofit2.http.GET

interface AppRetrofitApi {

    @GET("api/products")
    suspend fun getProducts(): ApiResponse
}