package com.fausto.data.repository

import com.fausto.data.model.BreedImageResponse
import com.fausto.data.model.BreedResponse
import com.fausto.data.model.BreedsResponse
import com.fausto.model.BreedsModel

/**
 * This layer is an API for the rest of the app and encapsulates the app core functionalities.
 * All functions are exposed as suspend functions because they are considered asynchronous operations.
 * If we were working with Java, these functions would be exposed as RxJava operations
 * */

interface CatsRepository {
    suspend fun getBreeds(): List<BreedsModel>
    suspend fun getBreedsBySearch(breedQuery: String): List<BreedsResponse>
    suspend fun getBreedById(breedId: String): BreedResponse
    suspend fun getImagesById(
        breedId: String
    ): List<BreedImageResponse>
}