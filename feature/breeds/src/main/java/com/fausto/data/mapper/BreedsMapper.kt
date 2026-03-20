package com.fausto.data.mapper

import com.fausto.data.dto.BreedDTO
import com.fausto.data.dto.BreedDetailDTO
import com.fausto.data.dto.BreedImageDTO
import com.fausto.data.dto.BreedsDTO
import com.fausto.data.dto.WeightDTO
import com.fausto.domain.model.BreedsModel
import com.fausto.designsystem.model.UIBreedDetailModel
import com.fausto.designsystem.model.UIBreedsModel
import com.fausto.designsystem.model.UIWeightModel
import com.fausto.domain.model.BreedDetailModel
import com.fausto.domain.model.BreedImageModel
import com.fausto.domain.model.BreedModel
import com.fausto.domain.model.WeightModel

fun BreedsDTO.toModel(): BreedsModel {
    return BreedsModel(
        section = name?.firstOrNull().toString(),
        queryBreedId = queryBreedId ?: "",
        referenceImageId = referenceImageId ?: "",
        name = name ?: ""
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

fun BreedDTO.toModel(): BreedModel {
    return BreedModel(id = id ?: "",
        url = url ?: "",
        /**
         * first() is called here because the backend always returns a list containing a single object
         * */
        breedDetails = breeds.first().toModel()
    )
}

fun BreedDetailDTO.toModel(): BreedDetailModel {
    return BreedDetailModel(
        weight = weight.toModel(),
        id = id ?: "",
        name = name ?: "",
        temperament = temperament ?: "",
        origin = origin ?: "",
        description = description ?: "",
        lifeSpan = lifeSpan ?: ""
    )
}

fun BreedDetailModel.toUIModel(): UIBreedDetailModel {
    return UIBreedDetailModel(
        weight = weight.toUIModel(),
        id = id,
        name = name,
        temperament = temperament,
        origin = origin,
        description = description,
        lifeSpan = lifeSpan
    )
}

fun WeightDTO.toModel(): WeightModel {
    return WeightModel(
        imperial = imperial ?: "N/A", metric = metric ?: "N/A"
    )
}

fun WeightModel.toUIModel(): UIWeightModel {
    return UIWeightModel(
        imperial = imperial, metric = metric
    )
}

fun BreedImageDTO.toModel(): BreedImageModel {
    return BreedImageModel(
        url = url ?: ""
    )
}