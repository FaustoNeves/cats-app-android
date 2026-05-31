package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class ResetPasswordRequestDTO(
    val token: String, val password: String, val confirmPassword: String
)
