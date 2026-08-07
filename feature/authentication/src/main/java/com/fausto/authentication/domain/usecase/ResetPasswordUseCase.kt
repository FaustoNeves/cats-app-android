package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.AccessTokenModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface ResetPasswordUseCase {
    suspend fun resetPassword(
        token: String, newPassword: String, confirmPassword: String
    ): ResultWrapper<AccessTokenModel>
}

class ResetPasswordUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    ResetPasswordUseCase {
    override suspend fun resetPassword(
        token: String, newPassword: String, confirmPassword: String
    ): ResultWrapper<AccessTokenModel> {
        return authenticationRepository.resetPassword(
            token = token, newPassword = newPassword, confirmPassword = confirmPassword
        )
    }
}