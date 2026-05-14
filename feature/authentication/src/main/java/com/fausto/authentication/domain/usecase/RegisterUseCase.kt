package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.VerificationModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface RegisterUseCase {
    suspend fun register(
        email: String,
        password: String,
        confirmPassword: String
    ): ResultWrapper<VerificationModel>
}

class RegisterUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    RegisterUseCase {
    override suspend fun register(
        email: String, password: String, confirmPassword: String
    ): ResultWrapper<VerificationModel> =
        authenticationRepository.register(email, password, confirmPassword)
}