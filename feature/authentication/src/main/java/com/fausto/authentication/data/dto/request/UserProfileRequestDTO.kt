package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class UserProfileRequestDTO(val name: String)