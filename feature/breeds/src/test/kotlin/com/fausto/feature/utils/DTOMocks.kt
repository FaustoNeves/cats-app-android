package com.fausto.feature.utils

import com.fausto.data.dto.response.BreedDetailDTO
import com.fausto.data.dto.BreedImageResponseDTO
import com.fausto.data.dto.response.BreedResponseDTO
import com.fausto.data.dto.response.WeightResponseDTO
import com.fausto.domain.model.BreedDetailModel
import com.fausto.domain.model.BreedImageModel
import com.fausto.domain.model.BreedModel
import com.fausto.domain.model.WeightModel
import com.fausto.data.dto.response.BreedsResponseDTO
import com.fausto.domain.model.BreedsModel

val mockBreedsDTO = listOf(
    BreedsResponseDTO(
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
val mockWeightDTO = WeightResponseDTO(imperial = "imperial", metric = "metric")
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
    BreedResponseDTO(id = "id", url = "anyurl.com", breeds = listOf(mockBreedDetailDTO))
val mockBreedModel = BreedModel(id = "id", url = "anyurl.com", breedDetails = mockBreedDetailModel)
val mockBreedImageDTO = listOf(BreedImageResponseDTO(url = "url"))
val mockBreedImageModel = listOf(BreedImageModel(url = "url"))
const val mockImageId = "imageId"
const val mockQuerybreedId = "querybreedId"