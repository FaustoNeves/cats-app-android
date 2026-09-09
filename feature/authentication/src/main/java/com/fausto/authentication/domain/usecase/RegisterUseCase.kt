package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.RegisterModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface RegisterUseCase {
    suspend fun register(
        email: String,
        password: String,
        confirmPassword: String
    ): ResultWrapper<RegisterModel>
}

class RegisterUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    RegisterUseCase {
    override suspend fun register(
        email: String, password: String, confirmPassword: String
    ): ResultWrapper<RegisterModel> =
        authenticationRepository.register(email, password, confirmPassword)
}