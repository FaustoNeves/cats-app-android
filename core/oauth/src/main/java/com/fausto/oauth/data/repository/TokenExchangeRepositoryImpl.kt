package com.fausto.oauth.data.repository

import com.fausto.common.result.ResultWrapper
import com.fausto.datastore.repository.DataStorePreferencesRepository
import com.fausto.network.cats.apihelper.safeApiCall
import com.fausto.network.cats.apihelper.validateRequestAndFetchBody
import com.fausto.oauth.constants.CLIENT_ID
import com.fausto.oauth.constants.GRANT_TYPE
import com.fausto.oauth.constants.PKCE_STATE
import com.fausto.oauth.constants.PKCE_VERIFIER
import com.fausto.oauth.constants.REDIRECT_URI
import com.fausto.oauth.data.dto.request.TokenExchangeRequestDTO
import com.fausto.oauth.data.helper.STATE_ERROR_CODE
import com.fausto.oauth.data.helper.exceptionMessageMapper
import com.fausto.oauth.data.mapper.toModel
import com.fausto.oauth.data.service.OAuthService
import com.fausto.oauth.domain.model.TokenExchangeModel
import com.fausto.oauth.domain.repository.TokenExchangeRepository
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class TokenExchangeRepositoryImpl @Inject constructor(
    private val service: OAuthService,
    private val dataStorePreferencesRepository: DataStorePreferencesRepository
) : TokenExchangeRepository {
    override suspend fun tokenExchange(
        authorizationCode: String?, state: String?
    ): ResultWrapper<TokenExchangeModel> {
        val loadedState = dataStorePreferencesRepository.stringData(PKCE_STATE).firstOrNull()
        return if (loadedState == state) safeApiCall(apiCall = {
            val codeVerifier =
                dataStorePreferencesRepository.stringData(PKCE_VERIFIER).firstOrNull()
            service.tokenExchange(
                TokenExchangeRequestDTO(
                    grantType = GRANT_TYPE,
                    authorizationCode = authorizationCode,
                    redirectUri = REDIRECT_URI,
                    clientId = CLIENT_ID,
                    codeVerifier = codeVerifier,
                ).toFields()
            ).validateRequestAndFetchBody().toModel()
        })
        else ResultWrapper.Error(messageId = exceptionMessageMapper(STATE_ERROR_CODE))
    }
}