package com.fausto.data.repository

import com.fausto.common.result.ResultWrapper
import com.fausto.data.mapper.toModel
import com.fausto.data.service.BreedsService
import com.fausto.domain.model.BreedDetailsAndImagesModel
import com.fausto.domain.model.BreedsModel
import com.fausto.domain.repository.BreedsRepository
import javax.inject.Inject

class BreedsRepositoryImpl @Inject constructor(private val catsService: BreedsService) :
    BreedsRepository {

    override suspend fun getBreeds(): List<BreedsModel> {
        val response = catsService.getBreeds()
        val responseBody = response.body()
        return if (response.isSuccessful && responseBody?.isNotEmpty() == true) {
            responseBody.map { it.toModel() }
        } else listOf()
    }

    override suspend fun getBreedsBySearch(breedQuery: String): List<BreedsModel> =
        catsService.getBreedsBySearch(breedQuery).map { it.toModel() }

    override suspend fun getBreedDetails(
        breedId: String, imageId: String
    ): ResultWrapper<BreedDetailsAndImagesModel> {
        try {
            val response = catsService.getBreedDetails(breedId, imageId)
            val body = response.body()
            if (response.isSuccessful) {
                if (body != null) {
                    return ResultWrapper.Success(body.toModel())
                }
            } else {
                return ResultWrapper.Error()
            }
        } catch (exception: Exception) {
            return ResultWrapper.Error(exception)
        }
        return ResultWrapper.Error()
    }
}