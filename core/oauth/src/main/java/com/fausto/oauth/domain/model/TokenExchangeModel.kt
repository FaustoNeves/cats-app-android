package com.fausto.oauth.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class TokenExchangeModel(
    val accessToken: String,
    val scope: String,
    val tokenType: String,
    val expiresIn: Int,
)