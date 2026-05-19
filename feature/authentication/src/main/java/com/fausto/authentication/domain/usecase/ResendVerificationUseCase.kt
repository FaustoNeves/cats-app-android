package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.MessageModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface ResendVerificationUseCase {
    suspend fun resendVerification(email: String): ResultWrapper<MessageModel>
}

class ResendVerificationUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    ResendVerificationUseCase {
    override suspend fun resendVerification(email: String): ResultWrapper<MessageModel> =
        authenticationRepository.resendVerification(email)
}