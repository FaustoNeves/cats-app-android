package com.fausto.data.cats.model
import kotlinx.serialization.Serializable

@Serializable
data class WeightResponse(
    val imperial: String?, val metric: String?
)
