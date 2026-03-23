package com.fausto.data.repository

import com.fausto.common.result.ResultWrapper
import com.fausto.data.mapper.toModel
import com.fausto.data.service.BreedsService
import com.fausto.domain.model.BreedDetailsAndImagesModel
import com.fausto.domain.model.BreedsModel
import com.fausto.domain.repository.BreedsRepository
import com.fausto.network.cats.apihelper.safeApiCall
import retrofit2.HttpException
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
        return safeApiCall {
            val response = catsService.getBreedDetails(breedId, imageId)
            if (!response.isSuccessful) {
                throw HttpException(response)
            }
            val body = response.body() ?: throw Exception("Empty body")
            body.toModel()
        }
    }
}