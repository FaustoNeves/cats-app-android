package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val authenticationRepository: AuthenticationRepository) {
    suspend fun login(email: String, password: String): ResultWrapper<LoginModel> =
        authenticationRepository.login(email, password)
}