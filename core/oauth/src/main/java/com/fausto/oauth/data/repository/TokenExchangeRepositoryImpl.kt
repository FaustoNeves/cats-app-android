package com.fausto.oauth.data.repository

import com.fausto.common.result.ResultWrapper
import com.fausto.network.cats.apihelper.safeApiCall
import com.fausto.network.cats.apihelper.validateRequestAndFetchBody
import com.fausto.oauth.constants.CLIENT_ID
import com.fausto.oauth.constants.GRANT_TYPE
import com.fausto.oauth.constants.REDIRECT_URI
import com.fausto.oauth.data.dto.request.TokenExchangeRequestDTO
import com.fausto.oauth.data.mapper.toModel
import com.fausto.oauth.data.service.OAuthService
import com.fausto.oauth.domain.model.TokenExchangeModel
import com.fausto.oauth.domain.repository.TokenExchangeRepository
import javax.inject.Inject

class TokenExchangeRepositoryImpl @Inject constructor(private val service: OAuthService) :
    TokenExchangeRepository {
    override suspend fun tokenExchange(
        authorizationCode: String, codeVerifier: String
    ): ResultWrapper<TokenExchangeModel> = safeApiCall(apiCall = {
        service.tokenExchange(
            TokenExchangeRequestDTO(
                grantType = GRANT_TYPE,
                authorizationCode = authorizationCode,
                redirectUri = REDIRECT_URI,
                clientId = CLIENT_ID,
                codeVerifier = codeVerifier,
            )
        ).validateRequestAndFetchBody().toModel()
    })
}