package com.fausto.details.domain.repository

import com.fausto.details.domain.model.BreedImageModel
import com.fausto.details.domain.model.BreedModel

interface DetailsRepository {
    suspend fun getBreedById(imageId: String): BreedModel
    suspend fun getImagesById(
        breedId: String
    ): List<BreedImageModel>
}