package com.fausto.details.domain.usecase

import com.fausto.details.domain.repository.DetailsRepository
import com.fausto.domain.result.ResultWrapper
import javax.inject.Inject

fun interface GetImagesByIdUseCase {
    suspend fun getImagesById(breedId: String): ResultWrapper<List<com.fausto.details.domain.model.BreedImageModel>>
}

class GetImagesByIdUseCaseImpl @Inject constructor(private val catsRepository: DetailsRepository) :
    GetImagesByIdUseCase {
    override suspend fun getImagesById(breedId: String): ResultWrapper<List<com.fausto.details.domain.model.BreedImageModel>> {
        return try {
            val breedImageModel = catsRepository.getImagesById(breedId)
            ResultWrapper.Success(breedImageModel)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception)
        }
    }
}