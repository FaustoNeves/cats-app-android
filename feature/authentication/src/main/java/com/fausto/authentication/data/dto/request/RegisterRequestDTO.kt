package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequestDTO(val email: String, val password: String)
