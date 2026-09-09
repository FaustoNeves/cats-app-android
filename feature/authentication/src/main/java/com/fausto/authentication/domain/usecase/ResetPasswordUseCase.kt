package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.ResetPasswordModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface ResetPasswordUseCase {
    suspend fun resetPassword(
        token: String, newPassword: String, confirmPassword: String
    ): ResultWrapper<ResetPasswordModel>
}

class ResetPasswordUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    ResetPasswordUseCase {
    override suspend fun resetPassword(
        token: String, newPassword: String, confirmPassword: String
    ): ResultWrapper<ResetPasswordModel> {
        return authenticationRepository.resetPassword(
            token = token, newPassword = newPassword, confirmPassword = confirmPassword
        )
    }
}