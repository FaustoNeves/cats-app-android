package com.fausto.domain.usecase

import com.fausto.data.cats.repository.CatsRepository
import com.fausto.domain.result.ResultWrapper
import com.fausto.model.BreedImageModel
import javax.inject.Inject

fun interface GetImagesByIdUseCase {
    suspend fun getImagesById(breedId: String): ResultWrapper<List<BreedImageModel>>
}

class GetImagesByIdUseCaseImpl @Inject constructor(private val catsRepository: CatsRepository) :
    GetImagesByIdUseCase {
    override suspend fun getImagesById(breedId: String): ResultWrapper<List<BreedImageModel>> {
        return try {
            val breedImageModel = catsRepository.getImagesById(breedId)
            ResultWrapper.Success(breedImageModel)
        } catch (exception: Exception) {
            ResultWrapper.Error(exception)
        }
    }
}