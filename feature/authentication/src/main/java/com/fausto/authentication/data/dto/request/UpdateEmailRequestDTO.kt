package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateEmailRequestDTO(
    val newEmail: String? = null,
    val currentPassword: String,
)
