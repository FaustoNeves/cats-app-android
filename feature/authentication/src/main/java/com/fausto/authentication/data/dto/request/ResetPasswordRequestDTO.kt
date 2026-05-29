package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class ResetPasswordRequestDTO(
    val token: String, val newPassword: String, val confirmPassword: String
)
