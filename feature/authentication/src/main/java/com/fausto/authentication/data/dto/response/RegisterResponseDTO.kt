package com.fausto.authentication.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class RegisterResponseDTO(val code: String? = null)