package com.fausto.oauth.data.dto.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TokenExchangeRequestDTO(
    @SerialName("grant_type") val grantType: String,
    @SerialName("code") val authorizationCode: String,
    @SerialName("redirect_uri") val redirectUri: String,
    @SerialName("client_id") val clientId: String,
    @SerialName("code_verifier") val codeVerifier: String,
)