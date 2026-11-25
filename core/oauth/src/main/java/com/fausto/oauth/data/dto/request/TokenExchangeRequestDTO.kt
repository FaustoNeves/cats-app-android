package com.fausto.oauth.data.dto.request

data class TokenExchangeRequestDTO(
    val grantType: String,
    val authorizationCode: String?,
    val redirectUri: String,
    val clientId: String,
    val codeVerifier: String?,
) {
    fun toFields(): Map<String, String> = buildMap {
        put("grant_type", grantType)
        authorizationCode?.let { put("code", it) }
        put("redirect_uri", redirectUri)
        put("client_id", clientId)
        codeVerifier?.let { put("code_verifier", it) }
    }
}