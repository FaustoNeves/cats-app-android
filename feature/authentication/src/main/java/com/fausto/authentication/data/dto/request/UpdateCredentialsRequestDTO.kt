package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateCredentialsRequestDTO(
    val newEmail: String?, val currentPassword: String, val newPassword: String?
)
