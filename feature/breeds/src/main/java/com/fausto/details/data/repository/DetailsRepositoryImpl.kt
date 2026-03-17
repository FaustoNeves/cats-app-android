package com.fausto.details.data.repository

import com.fausto.details.data.mapper.toModel
import com.fausto.details.data.service.DetailsService
import com.fausto.details.domain.model.BreedImageModel
import com.fausto.details.domain.model.BreedModel
import com.fausto.details.domain.repository.DetailsRepository
import javax.inject.Inject

class DetailsRepositoryImpl @Inject constructor(private val detailsService: DetailsService) :
    DetailsRepository {

    override suspend fun getBreedById(imageId: String): BreedModel =
        detailsService.getBreedById(imageId).toModel()

    override suspend fun getImagesById(breedId: String): List<BreedImageModel> =
        detailsService.getImagesById(breedId).map { it.toModel() }
}