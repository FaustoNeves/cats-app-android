package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface LoginUseCase {
    suspend fun login(email: String, password: String): ResultWrapper<LoginModel>
}

class LoginUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    LoginUseCase {
    override suspend fun login(email: String, password: String): ResultWrapper<LoginModel> {
        return authenticationRepository.login(email, password)
    }
}