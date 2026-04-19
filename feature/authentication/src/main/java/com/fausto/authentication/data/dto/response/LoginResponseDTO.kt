package com.fausto.authentication.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseDTO(val token: String)