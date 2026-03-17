package com.fausto.catalog.data.mapper

import com.fausto.catalog.data.dto.BreedsDTO
import com.fausto.catalog.domain.model.BreedsModel

fun BreedsDTO.toModel(): BreedsModel {
    return BreedsModel(
        section = name?.firstOrNull().toString(),
        queryBreedId = queryBreedId ?: "",
        referenceImageId = referenceImageId ?: "",
        name = name ?: ""
    )
}