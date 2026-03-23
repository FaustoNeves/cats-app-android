package com.fausto.domain.usecase

import com.fausto.domain.model.BreedsModel
import com.fausto.domain.repository.BreedsRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface GetBreedsBySearchUseCase {
    suspend fun getBreedsBySearch(breedQuery: String): ResultWrapper<List<BreedsModel>>
}

class GetBreedsBySearchUseCaseImpl @Inject constructor(
    private val breedsRepository: BreedsRepository
) : GetBreedsBySearchUseCase {
    override suspend fun getBreedsBySearch(breedQuery: String): ResultWrapper<List<BreedsModel>> {
        return try {
            val breedsModel = breedsRepository.getBreedsBySearch(breedQuery)
            ResultWrapper.Success(breedsModel)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception.message.toString())
        }
    }
}