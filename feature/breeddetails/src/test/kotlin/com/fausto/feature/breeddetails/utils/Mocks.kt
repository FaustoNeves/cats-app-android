package com.fausto.feature.breeddetails.utils

import com.fausto.model.BreedDetailModel
import com.fausto.model.BreedImageModel
import com.fausto.model.BreedModel
import com.fausto.model.WeightModel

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

