package com.fausto.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class WeightResponseDTO(
    val imperial: String?, val metric: String?
)
