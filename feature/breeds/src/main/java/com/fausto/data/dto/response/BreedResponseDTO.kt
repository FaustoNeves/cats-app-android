package com.fausto.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class BreedResponseDTO(
    val id: String?, val url: String?, val breed: BreedDetailDTO
)
