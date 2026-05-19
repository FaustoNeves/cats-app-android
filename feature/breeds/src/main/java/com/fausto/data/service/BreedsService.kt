package com.fausto.data.service

import com.fausto.data.dto.response.BreedDetailsAndImagesResponseDTO
import com.fausto.data.dto.response.BreedsResponseDTO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BreedsService {

    @GET("cats/breeds")
    suspend fun getBreeds(): Response<List<BreedsResponseDTO>>

    @GET("cats/breeds/search")
    suspend fun getBreedsBySearch(@Query("name") breedQuery: String): Response<List<BreedsResponseDTO>>

    @GET("cats/breeds/details/{breedId}")
    suspend fun getBreedDetails(
        @Path("breedId") breedId: String,
        @Query("imageId") imageId: String
    ): Response<BreedDetailsAndImagesResponseDTO>
}