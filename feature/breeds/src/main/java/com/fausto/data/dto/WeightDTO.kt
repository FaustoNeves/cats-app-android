package com.fausto.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class WeightDTO(
    val imperial: String?, val metric: String?
)
