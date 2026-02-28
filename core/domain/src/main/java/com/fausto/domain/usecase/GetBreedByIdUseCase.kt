package com.fausto.domain.usecase

import com.fausto.data.cats.repository.CatsRepository
import com.fausto.model.BreedModel
import com.fausto.domain.result.ResultWrapper
import javax.inject.Inject

fun interface GetBreedByIdUseCase {
    suspend fun getBreedById(imageId: String): ResultWrapper<BreedModel>
}

class GetBreedByIdUseCaseImpl @Inject constructor(private val catsRepository: CatsRepository) :
    GetBreedByIdUseCase {
    override suspend fun getBreedById(imageId: String): ResultWrapper<BreedModel> {
        return try {
            val breedModel = catsRepository.getBreedById(imageId)
            ResultWrapper.Success(breedModel)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception)
        }
    }
}