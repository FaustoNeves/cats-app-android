package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class DeleteUserProfileRequestDTO(val currentPassword: String)
