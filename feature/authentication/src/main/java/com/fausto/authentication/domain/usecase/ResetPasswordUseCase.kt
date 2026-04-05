package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.VerificationModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

class ResetPasswordUseCase @Inject constructor(private val authenticationRepository: AuthenticationRepository) {
    suspend fun resetPassword(
        token: String, newPassword: String
    ): ResultWrapper<VerificationModel> {
        return authenticationRepository.resetPassword(token, newPassword)
    }
}