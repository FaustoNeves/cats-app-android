package com.fausto.catalog.data.service

import com.fausto.catalog.data.dto.BreedsDTO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface CatalogService {

    @GET("cats/breeds")
    suspend fun getBreeds(): Response<List<BreedsDTO>>

    @GET("cats/breeds/search")
    suspend fun getBreedsBySearch(@Query("name") breedQuery: String): List<BreedsDTO>
}