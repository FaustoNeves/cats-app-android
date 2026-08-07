package com.fausto.authentication.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class AccessTokenDTO(val message: String, val accessToken: String)