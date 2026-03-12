package com.fausto.data.cats.repository

import com.fausto.data.cats.mapper.toModel
import com.fausto.data.cats.rest.CatsService
import com.fausto.model.BreedImageModel
import com.fausto.model.BreedModel
import com.fausto.model.BreedsModel
import javax.inject.Inject

class CatsRepositoryImpl @Inject constructor(
    private val catsService: CatsService,
) : CatsRepository {

    override suspend fun getBreeds(): List<BreedsModel> {
        val response = catsService.getBreeds()
        val responseBody = catsService.getBreeds().body()
        return if (response.isSuccessful && responseBody?.isNotEmpty() == true) {
            responseBody.map { it.toModel() }
        } else listOf()
    }

    override suspend fun getBreedsBySearch(breedQuery: String) =
        catsService.getBreedsBySearch(breedQuery).map { it.toModel() }

    override suspend fun getBreedById(
        imageId: String
    ): BreedModel = catsService.getBreedById(imageId).toModel()

    override suspend fun getImagesById(breedId: String): List<BreedImageModel> =
        catsService.getImagesById(breedId = breedId).map { it.toModel() }
}