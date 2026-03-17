package com.fausto.catalog.data.repository

import com.fausto.catalog.data.mapper.toModel
import com.fausto.catalog.data.service.CatalogService
import com.fausto.catalog.domain.repository.BreedsRepository
import javax.inject.Inject

class BreedsRepositoryImpl @Inject constructor(private val catsService: CatalogService) :
    BreedsRepository {

    override suspend fun getBreeds(): List<com.fausto.catalog.domain.model.BreedsModel> {
        val response = catsService.getBreeds()
        val responseBody = response.body()
        return if (response.isSuccessful && responseBody?.isNotEmpty() == true) {
            responseBody.map { it.toModel() }
        } else listOf()
    }

    override suspend fun getBreedsBySearch(breedQuery: String) =
        catsService.getBreedsBySearch(breedQuery).map { it.toModel() }
}