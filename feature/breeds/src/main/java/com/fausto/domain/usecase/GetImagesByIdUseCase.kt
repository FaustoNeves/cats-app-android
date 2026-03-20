package com.fausto.domain.usecase

import com.fausto.domain.model.BreedImageModel
import com.fausto.domain.repository.BreedsRepository
import com.fausto.domain.result.ResultWrapper
import javax.inject.Inject

fun interface GetImagesByIdUseCase {
    suspend fun getImagesById(breedId: String): ResultWrapper<List<BreedImageModel>>
}

class GetImagesByIdUseCaseImpl @Inject constructor(private val breedsRepository: BreedsRepository) :
    GetImagesByIdUseCase {
    override suspend fun getImagesById(breedId: String): ResultWrapper<List<BreedImageModel>> {
        return try {
            val breedImageModel = breedsRepository.getImagesById(breedId)
            ResultWrapper.Success(breedImageModel)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception)
        }
    }
}