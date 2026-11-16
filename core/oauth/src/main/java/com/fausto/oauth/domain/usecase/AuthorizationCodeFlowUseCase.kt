package com.fausto.oauth.domain.usecase

import com.fausto.common.result.ResultWrapper
import com.fausto.oauth.domain.repository.AuthorizationRepository
import javax.inject.Inject

fun interface AuthorizationCodeFlowUseCase {
    suspend fun authorizationCodeFlow(baseUrl: String): ResultWrapper<String>
}

class AuthorizationCodeFlowUseCaseImpl @Inject constructor(
    private val authorizationRepository: AuthorizationRepository,
) : AuthorizationCodeFlowUseCase {
    override suspend fun authorizationCodeFlow(
        baseUrl: String
    ): ResultWrapper<String> {
        return authorizationRepository.buildAuthorizeUrl(baseUrl)
    }
}