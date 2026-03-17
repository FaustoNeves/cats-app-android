package com.fausto.details.domain.usecase

import com.fausto.details.domain.model.BreedImageModel
import com.fausto.details.domain.repository.DetailsRepository
import com.fausto.domain.result.ResultWrapper
import javax.inject.Inject

fun interface GetImagesByIdUseCase {
    suspend fun getImagesById(breedId: String): ResultWrapper<List<BreedImageModel>>
}

class GetImagesByIdUseCaseImpl @Inject constructor(private val detailsRepository: DetailsRepository) :
    GetImagesByIdUseCase {
    override suspend fun getImagesById(breedId: String): ResultWrapper<List<BreedImageModel>> {
        return try {
            val breedImageModel = detailsRepository.getImagesById(breedId)
            ResultWrapper.Success(breedImageModel)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception)
        }
    }
}