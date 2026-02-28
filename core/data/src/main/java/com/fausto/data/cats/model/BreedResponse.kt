package com.fausto.data.cats.model

import kotlinx.serialization.Serializable

@Serializable
data class BreedResponse(
    val id: String?, val url: String?, val breeds: List<BreedDetailResponse>
)
