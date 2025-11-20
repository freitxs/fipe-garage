package com.example.fipegarage.data.api

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import com.squareup.moshi.Moshi


// Base URL: https://parallelum.com.br/fipe/api/v1/carros/
// Endpoints used here mirror the public FIPE mirror.


interface FipeService {
    companion object {
        fun create(): FipeService {
            val moshi = Moshi.Builder()
                .build()
            val retrofit = Retrofit.Builder()
                .baseUrl("https://parallelum.com.br/fipe/api/v1/carros/")
                .addConverterFactory(MoshiConverterFactory.create(moshi))
                .build()
            return retrofit.create(FipeService::class.java)
        }
    }

    @GET("marcas")
    suspend fun getBrands(): List<BrandDto>

    @GET("marcas/{brandId}/modelos")
    suspend fun getModels(@Path("brandId") brandId: String): ModelsResponseDto

    @GET("marcas/{brandId}/modelos/{modelId}/anos")
    suspend fun getYears(
        @Path("brandId") brandId: String,
        @Path("modelId") modelId: String
    ): List<YearDto>

    @GET("marcas/{brandId}/modelos/{modelId}/anos/{yearId}")
    suspend fun getPrice(
        @Path("brandId") brandId: String,
        @Path("modelId") modelId: String,
        @Path("yearId") yearId: String
    ): PriceDto
}

@JsonClass(generateAdapter = true)
data class BrandDto(
    @Json(name = "codigo") val code: String,
    @Json(name = "nome") val name: String
)

@JsonClass(generateAdapter = true)
data class ModelItemDto(
    @Json(name = "codigo") val code: String,
    @Json(name = "nome") val name: String
)

@JsonClass(generateAdapter = true)
data class ModelsResponseDto(
    @Json(name = "modelos") val models: List<ModelItemDto>
)

@JsonClass(generateAdapter = true)
data class YearDto(
    @Json(name = "codigo") val code: String,
    @Json(name = "nome") val name: String
)

@JsonClass(generateAdapter = true)
data class PriceDto(
    @Json(name = "Valor") val value: String,
    @Json(name = "Marca") val brand: String,
    @Json(name = "Modelo") val model: String,
    @Json(name = "AnoModelo") val year: Int,
    @Json(name = "Combustivel") val fuel: String,
    @Json(name = "CodigoFipe") val fipeCode: String,
    @Json(name = "MesReferencia") val reference: String
)
