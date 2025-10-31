package com.fausto.data.service

import com.fausto.data.model.BreedImageResponse
import com.fausto.data.model.BreedResponse
import com.fausto.data.model.BreedsResponse

interface CatsService {

    suspend fun getBreeds(): List<BreedsResponse>

    suspend fun getBreedsBySearch(breedQuery: String): List<BreedsResponse>

    suspend fun getBreedById(breedId: String): BreedResponse

    suspend fun getImagesById(breedId: String): List<BreedImageResponse>
}