package com.fausto.domain.usecase

import com.fausto.domain.model.BreedModel
import com.fausto.domain.repository.BreedsRepository
import com.fausto.domain.result.ResultWrapper
import javax.inject.Inject

fun interface GetBreedByIdUseCase {
    suspend fun getBreedById(imageId: String): ResultWrapper<BreedModel>
}

class GetBreedByIdUseCaseImpl @Inject constructor(private val breedsRepository: BreedsRepository) :
    GetBreedByIdUseCase {
    override suspend fun getBreedById(imageId: String): ResultWrapper<BreedModel> {
        return try {
            val breedModel = breedsRepository.getBreedById(imageId)
            ResultWrapper.Success(breedModel)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception)
        }
    }
}