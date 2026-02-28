package com.fausto.data.cats.mapper

import com.fausto.data.cats.model.BreedDetailResponse
import com.fausto.data.cats.model.BreedResponse
import com.fausto.data.cats.model.WeightResponse
import com.fausto.model.BreedDetailModel
import com.fausto.model.BreedModel
import com.fausto.model.WeightModel

fun BreedResponse.toModel(): BreedModel {
    return BreedModel(id = id ?: "",
        url = url ?: "",
        /**
         * first() is called here because the backend always returns a list containing a single object
         * */
        breedDetails = breeds.first().toModel()
    )
}

fun BreedDetailResponse.toModel(): BreedDetailModel {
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

fun WeightResponse.toModel(): WeightModel {
    return WeightModel(
        imperial = imperial ?: "N/A", metric = metric ?: "N/A"
    )
}