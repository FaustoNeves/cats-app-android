package com.fausto.catalog.domain.repository

import com.fausto.catalog.domain.model.BreedsModel

interface BreedsRepository {
    suspend fun getBreeds(): List<BreedsModel>
    suspend fun getBreedsBySearch(breedQuery: String): List<BreedsModel>
}