package com.fausto.data.mapper

import com.fausto.network.cats.constants.BREED_DATA_NOT_AVAILABLE
import com.fausto.data.dto.BreedImageResponseDTO
import com.fausto.data.dto.response.BreedDetailDTO
import com.fausto.data.dto.response.BreedDetailsAndImagesResponseDTO
import com.fausto.data.dto.response.BreedResponseDTO
import com.fausto.data.dto.response.BreedsResponseDTO
import com.fausto.data.dto.response.WeightResponseDTO
import com.fausto.designsystem.model.UIBreedDetailModel
import com.fausto.designsystem.model.UIBreedsModel
import com.fausto.designsystem.model.UIWeightModel
import com.fausto.domain.model.BreedDetailModel
import com.fausto.domain.model.BreedDetailsAndImagesModel
import com.fausto.domain.model.BreedImageModel
import com.fausto.domain.model.BreedModel
import com.fausto.domain.model.BreedsModel
import com.fausto.domain.model.WeightModel

fun BreedsResponseDTO.toModel(): BreedsModel {
    return BreedsModel(
        section = name?.firstOrNull().toString(),
        queryBreedId = queryBreedId ?: "",
        referenceImageId = referenceImageId ?: "",
        name = name ?: ""
    )
}

fun BreedDetailsAndImagesResponseDTO.toModel(): BreedDetailsAndImagesModel =
    BreedDetailsAndImagesModel(
        breedModel = breedResponse?.toModel() ?: throw IllegalStateException(
            BREED_DATA_NOT_AVAILABLE
        ),
        breedImageModel = breedImageResponse.map { it.toModel() })

fun BreedResponseDTO.toModel(): BreedModel {
    return BreedModel(
        id = id ?: "",
        url = url ?: "",
        breedDetails = breed.toModel()
    )
}

fun BreedImageResponseDTO.toModel(): BreedImageModel {
    return BreedImageModel(
        url = url ?: ""
    )
}

fun BreedDetailDTO.toModel(): BreedDetailModel {
    return BreedDetailModel(
        weight = weight?.toModel(),
        id = id ?: "",
        name = name ?: "",
        temperament = temperament ?: "",
        origin = origin ?: "",
        description = description ?: "",
        lifeSpan = lifeSpan ?: ""
    )
}

fun WeightResponseDTO.toModel(): WeightModel {
    return WeightModel(
        imperial = imperial ?: "N/A", metric = metric ?: "N/A"
    )
}

fun BreedsModel.toUIModel(): UIBreedsModel {
    return UIBreedsModel(
        section = section,
        queryBreedId = queryBreedId,
        referenceImageId = referenceImageId,
        name = name
    )
}

fun BreedDetailModel.toUIModel(): UIBreedDetailModel {
    return UIBreedDetailModel(
        weight = weight?.toUIModel(),
        id = id,
        name = name,
        temperament = temperament,
        origin = origin,
        description = description,
        lifeSpan = lifeSpan
    )
}

fun WeightModel.toUIModel(): UIWeightModel {
    return UIWeightModel(
        imperial = imperial, metric = metric
    )
}

