package com.fausto.domain.repository

import com.fausto.domain.model.BreedImageModel
import com.fausto.domain.model.BreedModel
import com.fausto.domain.model.BreedsModel

interface BreedsRepository {
    suspend fun getBreeds(): List<BreedsModel>
    suspend fun getBreedsBySearch(breedQuery: String): List<BreedsModel>
    suspend fun getBreedById(imageId: String): BreedModel
    suspend fun getImagesById(
        breedId: String
    ): List<BreedImageModel>
}