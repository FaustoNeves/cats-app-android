package com.fausto.data.repository

import com.fausto.data.mapper.toModel
import com.fausto.data.service.CatsService
import com.fausto.model.BreedImageModel
import com.fausto.model.BreedModel
import com.fausto.model.BreedsModel
import javax.inject.Inject

class CatsRepositoryImpl @Inject constructor(
    private val catsService: CatsService,
) : CatsRepository {

    override suspend fun getBreeds(): List<BreedsModel> =
        catsService.getBreeds().map { it.toModel() }

    override suspend fun getBreedsBySearch(breedQuery: String) =
        catsService.getBreedsBySearch(breedQuery).map { it.toModel() }

    override suspend fun getBreedById(
        breedId: String
    ): BreedModel = catsService.getBreedById(breedId).toModel()

    override suspend fun getImagesById(breedId: String): List<BreedImageModel> =
        catsService.getImagesById(breedId = breedId).map { it.toModel() }
}