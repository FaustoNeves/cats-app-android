package com.fausto.domain.usecase

import com.fausto.common.result.ResultWrapper
import com.fausto.domain.model.BreedsModel
import com.fausto.domain.repository.BreedsRepository
import javax.inject.Inject

interface GetBreedsUseCase {
    suspend fun getBreedsWithinCoroutines(): ResultWrapper<List<BreedsModel>>
}

class GetBreedsUseCaseImpl @Inject constructor(private val breedsRepository: BreedsRepository) :
    GetBreedsUseCase {

    override suspend fun getBreedsWithinCoroutines(): ResultWrapper<List<BreedsModel>> {
        return try {
            val breeds = breedsRepository.getBreeds()
            ResultWrapper.Success(breeds)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception.message.toString())
        }
    }
}