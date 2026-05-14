package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateCredentialsRequestDTO(
    val currentPassword: String, val newEmail: String?, val newPassword: String?
)
