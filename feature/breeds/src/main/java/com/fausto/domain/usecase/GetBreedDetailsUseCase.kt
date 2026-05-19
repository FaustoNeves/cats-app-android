package com.fausto.domain.usecase

import com.fausto.common.result.ResultWrapper
import com.fausto.domain.model.BreedDetailsAndImagesModel
import com.fausto.domain.repository.BreedsRepository
import javax.inject.Inject

fun interface GetBreedDetailsUseCase {
    suspend fun getBreedById(
        breedId: String,
        imageId: String
    ): ResultWrapper<BreedDetailsAndImagesModel>
}

class GetBreedDetailsUseCaseImpl @Inject constructor(private val breedsRepository: BreedsRepository) :
    GetBreedDetailsUseCase {
    override suspend fun getBreedById(
        breedId: String,
        imageId: String
    ): ResultWrapper<BreedDetailsAndImagesModel> {
        return breedsRepository.getBreedDetails(breedId, imageId)
    }
}