package com.fausto.feature.utils

import com.fausto.details.data.dto.BreedDetailDTO
import com.fausto.details.data.dto.BreedImageDTO
import com.fausto.details.data.dto.BreedDTO
import com.fausto.details.data.dto.WeightDTO
import com.fausto.details.domain.model.BreedDetailModel
import com.fausto.details.domain.model.BreedImageModel
import com.fausto.details.domain.model.BreedModel
import com.fausto.details.domain.model.WeightModel

val mockBreedsDTO = listOf(
    com.fausto.catalog.data.dto.BreedsDTO(
        queryBreedId = "abys",
        referenceImageId = "abys.com",
        name = "Abyssinian",
    )
)
val mockBreedsModel = listOf(
    com.fausto.catalog.domain.model.BreedsModel(
        section = "A", queryBreedId = "abys", referenceImageId = "abys.com", name = "Abyssinian"
    )
)
val mockWeightDTO = WeightDTO(imperial = "imperial", metric = "metric")
val mockWeightModel = WeightModel(imperial = "imperial", metric = "metric")
val mockBreedDetailDTO = BreedDetailDTO(
    mockWeightDTO,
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
val mockBreedDTO =
    BreedDTO(id = "id", url = "anyurl.com", breeds = listOf(mockBreedDetailDTO))
val mockBreedModel = BreedModel(id = "id", url = "anyurl.com", breedDetails = mockBreedDetailModel)
val mockBreedImageDTO = listOf(BreedImageDTO(url = "url"))
val mockBreedImageModel = listOf(BreedImageModel(url = "url"))
const val mockImageId = "imageId"
const val mockQuerybreedId = "querybreedId"