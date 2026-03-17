package com.fausto.details.data.service

import com.fausto.details.data.dto.BreedDTO
import com.fausto.details.data.dto.BreedImageDTO
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DetailsService {

    @GET("cats/details/{imageId}")
    suspend fun getBreedById(
        @Path("imageId") imageId: String
    ): BreedDTO

    @GET("cats/images/search")
    suspend fun getImagesById(
        @Query("breedId") breedId: String,
    ): List<BreedImageDTO>
}