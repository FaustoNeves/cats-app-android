package com.fausto.authentication.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class UpdateCredentialsResponseDTO(
    val token: String? = null, val code: String? = null
)
