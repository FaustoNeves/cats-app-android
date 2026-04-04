package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.VerificationModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

class RegisterUseCase @Inject constructor(private val authenticationRepository: AuthenticationRepository) {
    suspend fun register(email: String, password: String): ResultWrapper<VerificationModel> =
        authenticationRepository.register(email, password)
}