package com.fausto.oauth.domain.usecase

import com.fausto.common.result.ResultWrapper
import com.fausto.oauth.domain.model.TokenExchangeModel
import com.fausto.oauth.domain.repository.TokenExchangeRepository
import javax.inject.Inject

fun interface TokenExchangeUseCase {
    suspend fun tokenExchange(
        authorizationCode: String, codeVerifier: String
    ): ResultWrapper<TokenExchangeModel>
}

class TokenExchangeUseCaseImpl @Inject constructor(private val tokenExchangeRepository: TokenExchangeRepository) :
    TokenExchangeUseCase {
    override suspend fun tokenExchange(
        authorizationCode: String, codeVerifier: String
    ): ResultWrapper<TokenExchangeModel> =
        tokenExchangeRepository.tokenExchange(authorizationCode, codeVerifier)
}