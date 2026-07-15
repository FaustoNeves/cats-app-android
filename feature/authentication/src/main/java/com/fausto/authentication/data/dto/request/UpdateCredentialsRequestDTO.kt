package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateCredentialsRequestDTO(
    val newEmail: String? = null,
    val currentPassword: String,
    val newPassword: String? = null,
    val confirmNewPassword: String? = null
)
