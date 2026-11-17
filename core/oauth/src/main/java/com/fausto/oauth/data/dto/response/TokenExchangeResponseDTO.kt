package com.fausto.oauth.data.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TokenExchangeResponseDTO(
    @SerialName("access_token") val accessToken: String,
    val scope: String,
    @SerialName("token_type") val tokenType: String,
    @SerialName("expires_in") val expiresIn: Int,
)