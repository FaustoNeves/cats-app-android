package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import com.fausto.persistence.repository.TokenRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface LoginUseCase {
    suspend fun login(email: String, password: String): ResultWrapper<LoginModel>
    suspend fun displayAccessToken(): Flow<String?>
}

class LoginUseCaseImpl @Inject constructor(
    private val authenticationRepository: AuthenticationRepository,
    private val tokenRepository: TokenRepository
) : LoginUseCase {
    override suspend fun login(email: String, password: String): ResultWrapper<LoginModel> {
        val loginResult = authenticationRepository.login(email, password)
        if (loginResult is ResultWrapper.Success) {
            tokenRepository.saveToken(loginResult.data.token)
        }
        return loginResult
    }

    override suspend fun displayAccessToken(): Flow<String?> {
        return tokenRepository.accessToken
    }
}