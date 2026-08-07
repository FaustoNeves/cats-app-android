package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdatePasswordRequestDTO(
    val currentPassword: String? = null,
    val newPassword: String? = null,
    val confirmNewPassword: String? = null
)
