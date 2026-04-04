package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.VerificationModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

class ForgotPasswordUseCase @Inject constructor(private val authenticationRepository: AuthenticationRepository) {
    suspend fun forgotPassword(email: String): ResultWrapper<VerificationModel> =
        authenticationRepository.forgotPassword(email)
}
