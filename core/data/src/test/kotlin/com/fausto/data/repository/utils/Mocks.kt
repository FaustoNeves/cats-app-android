package com.fausto.data.repository.utils

import com.fausto.data.model.BreedDetailResponse
import com.fausto.data.model.BreedImageResponse
import com.fausto.data.model.BreedResponse
import com.fausto.data.model.BreedsResponse
import com.fausto.data.model.WeightResponse
import com.fausto.model.BreedDetailModel
import com.fausto.model.BreedImageModel
import com.fausto.model.BreedModel
import com.fausto.model.BreedsModel
import com.fausto.model.WeightModel

val mockBreedsResponse = listOf(
    BreedsResponse(
        queryBreedId = "abys",
        referenceImageId = "abys.com",
        name = "Abyssinian",
    )
)
val mockBreedsModel = listOf(
    BreedsModel(
        section = "A", queryBreedId = "abys", referenceImageId = "abys.com", name = "Abyssinian"
    )
)
val mockWeightResponse = WeightResponse(imperial = "imperial", metric = "metric")
val mockWeightModel = WeightModel(imperial = "imperial", metric = "metric")
val mockBreedDetailResponse = BreedDetailResponse(
    mockWeightResponse,
    id = "id",
    name = "abys",
    temperament = "temperament",
    origin = "origin",
    description = "descripton",
    lifeSpan = "lifespan"
)
val mockBreedDetailModel = BreedDetailModel(
    weight = mockWeightModel,
    id = "id",
    name = "abys",
    temperament = "temperament",
    origin = "origin",
    description = "descripton",
    lifeSpan = "lifespan"
)
val mockBreedResponse =
    BreedResponse(id = "id", url = "anyurl.com", breeds = listOf(mockBreedDetailResponse))
val mockBreedModel = BreedModel(id = "id", url = "anyurl.com", breedDetails = mockBreedDetailModel)
val mockBreedImageResponse = listOf(BreedImageResponse(url = "url"))
val mockBreedImageModel = listOf(BreedImageModel(url = "url"))
const val mockImageId = "imageId"
const val mockQuerybreedId = "querybreedId"