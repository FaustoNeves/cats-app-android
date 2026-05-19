package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class UserRequestDTO(
    val email: String, val password: String? = null, val confirmPassword: String? = null
)
