package com.fausto.domain.repository

import com.fausto.common.result.ResultWrapper
import com.fausto.domain.model.BreedDetailsAndImagesModel
import com.fausto.domain.model.BreedsModel

interface BreedsRepository {
    suspend fun getBreeds(): ResultWrapper<List<BreedsModel>>
    suspend fun getBreedsBySearch(breedQuery: String): ResultWrapper<List<BreedsModel>>
    suspend fun getBreedDetails(
        breedId: String,
        imageId: String
    ): ResultWrapper<BreedDetailsAndImagesModel>
}