package com.fausto.data.dto.response

import com.fausto.data.dto.BreedImageResponseDTO
import kotlinx.serialization.Serializable

@Serializable
data class BreedDetailsAndImagesResponseDTO(
    val breedResponse: BreedResponseDTO?,
    val breedImageResponse: List<BreedImageResponseDTO> = emptyList()
)