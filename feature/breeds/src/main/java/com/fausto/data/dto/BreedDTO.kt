package com.fausto.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class BreedDTO(
    val id: String?, val url: String?, val breeds: List<BreedDetailDTO>
)
