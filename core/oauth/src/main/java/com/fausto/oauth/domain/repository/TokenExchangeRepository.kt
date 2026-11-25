package com.fausto.oauth.domain.repository

import com.fausto.common.result.ResultWrapper
import com.fausto.oauth.domain.model.TokenExchangeModel

fun interface TokenExchangeRepository {
    suspend fun tokenExchange(
        authorizationCode: String?,
        state: String?
    ): ResultWrapper<TokenExchangeModel>
}
