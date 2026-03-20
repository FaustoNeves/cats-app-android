package com.fausto.data.service

import com.fausto.data.dto.BreedDTO
import com.fausto.data.dto.BreedImageDTO
import com.fausto.data.dto.BreedsDTO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BreedsService {

    @GET("cats/breeds")
    suspend fun getBreeds(): Response<List<BreedsDTO>>

    @GET("cats/breeds/search")
    suspend fun getBreedsBySearch(@Query("name") breedQuery: String): List<BreedsDTO>

    @GET("cats/details/{imageId}")
    suspend fun getBreedById(
        @Path("imageId") imageId: String
    ): BreedDTO

    @GET("cats/images/search")
    suspend fun getImagesById(
        @Query("breedId") breedId: String,
    ): List<BreedImageDTO>
}