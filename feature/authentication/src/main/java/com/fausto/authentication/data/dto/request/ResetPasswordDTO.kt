package com.fausto.authentication.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class ResetPasswordDTO(val token: String, val newPassword: String)
