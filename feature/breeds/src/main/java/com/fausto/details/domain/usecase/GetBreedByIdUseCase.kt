package com.fausto.details.domain.usecase

import com.fausto.details.domain.model.BreedModel
import com.fausto.details.domain.repository.DetailsRepository
import com.fausto.domain.result.ResultWrapper
import javax.inject.Inject

fun interface GetBreedByIdUseCase {
    suspend fun getBreedById(imageId: String): ResultWrapper<BreedModel>
}

class GetBreedByIdUseCaseImpl @Inject constructor(private val detailsRepository: DetailsRepository) :
    GetBreedByIdUseCase {
    override suspend fun getBreedById(imageId: String): ResultWrapper<BreedModel> {
        return try {
            val breedModel = detailsRepository.getBreedById(imageId)
            ResultWrapper.Success(breedModel)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception)
        }
    }
}