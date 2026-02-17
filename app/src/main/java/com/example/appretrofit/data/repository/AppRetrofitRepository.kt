package com.example.appretrofit.data.repository

import com.example.appretrofit.data.model.ProductDto
import com.example.appretrofit.data.remote.AppRetrofitApi

class AppRetrofitRepository(
    private val api: AppRetrofitApi
) {
    suspend fun getProducts(): List<ProductDto> =
        api.getProducts().results
}