package com.fausto.details.data.mapper

import com.fausto.details.domain.model.BreedImageModel

fun com.fausto.details.data.dto.BreedImageDTO.toModel(): BreedImageModel {
    return BreedImageModel(
        url = url ?: ""
    )
}