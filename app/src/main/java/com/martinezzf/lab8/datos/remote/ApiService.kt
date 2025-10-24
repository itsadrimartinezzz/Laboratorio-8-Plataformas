package com.martinezzf.lab8.datos.remote

import retrofit2.http.GET
import retrofit2.http.Query


data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val image: String
)

data class LocationDto(
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String
)

data class PagedResponse<T>(
    val results: List<T>
)


interface ApiService {
    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int? = null): PagedResponse<CharacterDto>

    @GET("location")
    suspend fun getLocations(@Query("page") page: Int? = null): PagedResponse<LocationDto>
}
