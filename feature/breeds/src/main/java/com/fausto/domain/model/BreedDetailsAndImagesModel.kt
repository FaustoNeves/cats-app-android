package com.fausto.domain.model

data class BreedDetailsAndImagesModel(
    val breedModel: BreedModel, val breedImageModel: List<BreedImageModel> = emptyList(
    )
)