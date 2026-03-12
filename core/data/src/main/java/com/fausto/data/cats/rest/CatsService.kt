package com.fausto.data.cats.rest

import com.fausto.data.cats.model.BreedImageResponse
import com.fausto.data.cats.model.BreedResponse
import com.fausto.data.cats.model.BreedsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CatsService {

    @GET("breeds")
    suspend fun getBreeds(): Response<List<BreedsResponse>>

    @GET("breeds/search")
    suspend fun getBreedsBySearch(@Query("name") breedQuery: String): List<BreedsResponse>

    @GET("details/{imageId}")
    suspend fun getBreedById(
        @Path("imageId") imageId: String
    ): BreedResponse

    @GET("images/search")
    suspend fun getImagesById(
        @Query("breedId") breedId: String,
    ): List<BreedImageResponse>
}