package com.fausto.data.repository

import com.fausto.data.mapper.toModel
import com.fausto.data.service.BreedsService
import com.fausto.domain.model.BreedImageModel
import com.fausto.domain.model.BreedModel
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


    override suspend fun getBreedById(imageId: String): BreedModel =
        catsService.getBreedById(imageId).toModel()

    override suspend fun getImagesById(breedId: String): List<BreedImageModel> =
        catsService.getImagesById(breedId).map { it.toModel() }
}