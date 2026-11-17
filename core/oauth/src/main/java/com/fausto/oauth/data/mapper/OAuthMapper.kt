package com.fausto.oauth.data.mapper

import com.fausto.oauth.data.dto.response.TokenExchangeResponseDTO
import com.fausto.oauth.domain.model.TokenExchangeModel

fun TokenExchangeResponseDTO.toModel() = TokenExchangeModel(
    accessToken = accessToken, scope = scope, tokenType = tokenType, expiresIn = expiresIn
)