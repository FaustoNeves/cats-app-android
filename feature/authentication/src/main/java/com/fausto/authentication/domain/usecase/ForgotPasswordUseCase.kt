package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.MessageModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface ForgotPasswordUseCase {
    suspend fun forgotPassword(email: String): ResultWrapper<MessageModel>
}

class ForgotPasswordUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    ForgotPasswordUseCase {
    override suspend fun forgotPassword(email: String): ResultWrapper<MessageModel> =
        authenticationRepository.forgotPassword(email)
}