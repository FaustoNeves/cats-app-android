package com.fausto.catalog.domain.usecase

import com.fausto.catalog.domain.model.BreedsModel
import com.fausto.catalog.domain.repository.BreedsRepository
import com.fausto.domain.result.ResultWrapper
import javax.inject.Inject

interface GetBreedsUseCase {
    suspend fun getBreedsWithinCoroutines(): ResultWrapper<List<BreedsModel>>
}

class GetBreedsUseCaseImpl @Inject constructor(private val catsRepository: BreedsRepository) :
    GetBreedsUseCase {

    override suspend fun getBreedsWithinCoroutines(): ResultWrapper<List<BreedsModel>> {
        return try {
            val breeds = catsRepository.getBreeds()
            ResultWrapper.Success(breeds)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception)
        }
    }
}