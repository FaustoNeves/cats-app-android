package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.MessageModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface ResetPasswordUseCase {
    suspend fun resetPassword(
        token: String, newPassword: String, confirmPassword: String
    ): ResultWrapper<MessageModel>
}

class ResetPasswordUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    ResetPasswordUseCase {
    override suspend fun resetPassword(
        token: String, newPassword: String, confirmPassword: String
    ): ResultWrapper<MessageModel> {
        return authenticationRepository.resetPassword(
            token = token, newPassword = newPassword, confirmPassword = confirmPassword
        )
    }
}