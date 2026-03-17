package com.fausto.catalog.data.mapper

import com.fausto.catalog.data.dto.BreedsDTO
import com.fausto.catalog.domain.model.BreedsModel
import com.fausto.designsystem.model.UIBreedsModel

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