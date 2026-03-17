package com.fausto.feature.details.utils

import com.fausto.details.domain.model.BreedDetailModel
import com.fausto.details.domain.model.BreedImageModel
import com.fausto.details.domain.model.BreedModel
import com.fausto.details.domain.model.WeightModel

val mockWeightModel = WeightModel(imperial = "imperial", metric = "metric")
val mockBreedDetailModel = BreedDetailModel(
    weight = mockWeightModel,
    id = "id",
    name = "abys",
    temperament = "temperament",
    origin = "origin",
    description = "descripton",
    lifeSpan = "lifespan"
)
val mockBreedModel = BreedModel(id = "id", url = "anyurl.com", breedDetails = mockBreedDetailModel)

val mockBreedImageModel = listOf(BreedImageModel(url = "url"))

const val mockImageId = "imageId"
const val mockQueryBreedId = "querybreedId"
const val mockErrorMessage = "mockErrorMessage"
val mockException = Exception(
    mockErrorMessage
)

