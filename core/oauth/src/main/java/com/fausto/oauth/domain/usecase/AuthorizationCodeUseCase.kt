package com.fausto.oauth.domain.usecase

import com.fausto.common.result.ResultWrapper
import com.fausto.oauth.domain.repository.AuthorizationRepository
import javax.inject.Inject

fun interface AuthorizationCodeUseCase {
    suspend fun authorizationCode(baseUrl: String): ResultWrapper<String>
}

class AuthorizationCodeUseCaseImpl @Inject constructor(
    private val authorizationRepository: AuthorizationRepository,
) : AuthorizationCodeUseCase {
    override suspend fun authorizationCode(
        baseUrl: String
    ): ResultWrapper<String> {
        return authorizationRepository.buildAuthorizeUrl(baseUrl)
    }
}