package com.fausto.details.data.mapper

import com.fausto.designsystem.model.UIBreedDetailModel
import com.fausto.designsystem.model.UIWeightModel
import com.fausto.details.data.dto.BreedDTO
import com.fausto.details.data.dto.BreedDetailDTO
import com.fausto.details.data.dto.WeightDTO
import com.fausto.details.domain.model.BreedDetailModel
import com.fausto.details.domain.model.BreedModel
import com.fausto.details.domain.model.WeightModel

fun BreedDTO.toModel(): BreedModel {
    return BreedModel(id = id ?: "",
        url = url ?: "",
        /**
         * first() is called here because the backend always returns a list containing a single object
         * */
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