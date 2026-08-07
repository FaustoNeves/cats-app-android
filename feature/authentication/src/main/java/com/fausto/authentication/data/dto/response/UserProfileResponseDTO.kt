package com.fausto.authentication.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class UserProfileResponseDTO(val email: String, val name: String?)
