package com.fausto.catalog.domain.usecase

import com.fausto.catalog.domain.repository.BreedsRepository
import com.fausto.domain.result.ResultWrapper
import javax.inject.Inject

fun interface GetBreedsBySearchUseCase {
    suspend fun getBreedsBySearch(breedQuery: String): ResultWrapper<List<com.fausto.catalog.domain.model.BreedsModel>>
}

class GetBreedsBySearchUseCaseImpl @Inject constructor(
    private val catsRepository: BreedsRepository
) : GetBreedsBySearchUseCase {
    override suspend fun getBreedsBySearch(breedQuery: String): ResultWrapper<List<com.fausto.catalog.domain.model.BreedsModel>> {
        return try {
            val breedsModel = catsRepository.getBreedsBySearch(breedQuery)
            ResultWrapper.Success(breedsModel)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception)
        }
    }
}