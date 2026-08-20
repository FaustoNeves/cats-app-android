package com.fausto.data.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BreedDetailDTO(
    val weight: WeightResponseDTO?,
    val id: String?,
    val name: String?,
    val temperament: String?,
    val origin: String?,
    val description: String?,
    @SerialName("life_span") val lifeSpan: String?,
)
