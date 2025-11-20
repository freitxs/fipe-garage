package com.example.fipegarage.data.repo

import com.example.fipegarage.data.api.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit

class FipeRepository(
    private val api: FipeService = defaultApi()
) {
    companion object {
        fun defaultApi(): FipeService {
            val logging = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BASIC
            }
            val client = OkHttpClient.Builder()
                .addInterceptor(logging)
                .connectTimeout(20, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS)
                .build()

            val retrofit = Retrofit.Builder()
                .baseUrl("https://parallelum.com.br/fipe/api/v1/carros/")
                .addConverterFactory(MoshiConverterFactory.create())
                .client(client)
                .build()
            return retrofit.create(FipeService::class.java)
        }
    }

    suspend fun getBrands() = withContext(Dispatchers.IO) { api.getBrands() }
    suspend fun getModels(brandId: String) = withContext(Dispatchers.IO) { api.getModels(brandId).models }
    suspend fun getYears(brandId: String, modelId: String) = withContext(Dispatchers.IO) { api.getYears(brandId, modelId) }
    suspend fun getPrice(brandId: String, modelId: String, yearId: String) = withContext(Dispatchers.IO) { api.getPrice(brandId, modelId, yearId) }
}