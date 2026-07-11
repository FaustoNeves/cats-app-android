package com.fausto.data.repository

import com.fausto.common.result.ResultWrapper
import com.fausto.data.mapper.toModel
import com.fausto.data.service.BreedsService
import com.fausto.domain.model.BreedDetailsAndImagesModel
import com.fausto.domain.model.BreedsModel
import com.fausto.domain.repository.BreedsRepository
import com.fausto.network.cats.apihelper.validateRequestAndFetchBody
import com.fausto.network.cats.apihelper.safeApiCall
import javax.inject.Inject

class BreedsRepositoryImpl @Inject constructor(private val catsService: BreedsService) :
    BreedsRepository {

    override suspend fun getBreeds(): ResultWrapper<List<BreedsModel>> {
        return safeApiCall(apiCall = { catsService.getBreeds().validateRequestAndFetchBody().map { it.toModel() } })
    }

    override suspend fun getBreedsBySearch(breedQuery: String): ResultWrapper<List<BreedsModel>> =
        safeApiCall(apiCall = {
            catsService.getBreedsBySearch(breedQuery).validateRequestAndFetchBody().map { it.toModel() }
        })

    override suspend fun getBreedDetails(
        breedId: String, imageId: String
    ): ResultWrapper<BreedDetailsAndImagesModel> {
        return safeApiCall(apiCall = {
            catsService.getBreedDetails(breedId, imageId).validateRequestAndFetchBody().toModel()
        })
    }
}