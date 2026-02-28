package com.fausto.domain.usecase

import com.fausto.data.cats.repository.CatsRepository
import com.fausto.domain.result.ResultWrapper
import com.fausto.model.BreedsModel
import javax.inject.Inject

fun interface GetBreedsBySearchUseCase {
    suspend fun getBreedsBySearch(breedQuery: String): ResultWrapper<List<BreedsModel>>
}

class GetBreedsBySearchUseCaseImpl @Inject constructor(
    private val catsRepository: CatsRepository
) : GetBreedsBySearchUseCase {
    override suspend fun getBreedsBySearch(breedQuery: String): ResultWrapper<List<BreedsModel>> {
        return try {
            val breedsModel = catsRepository.getBreedsBySearch(breedQuery)
            ResultWrapper.Success(breedsModel)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception)
        }
    }
}