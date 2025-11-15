package com.fausto.data.model
import kotlinx.serialization.Serializable

@Serializable
data class WeightResponse(
    val imperial: String?, val metric: String?
)
