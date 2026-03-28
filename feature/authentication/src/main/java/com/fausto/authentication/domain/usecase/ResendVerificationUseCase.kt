package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.VerificationModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface ResendVerificationUseCase {
    suspend fun resendVerification(email: String): ResultWrapper<VerificationModel>
}

class ResendVerificationUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    ResendVerificationUseCase {
    override suspend fun resendVerification(email: String): ResultWrapper<VerificationModel> =
        authenticationRepository.resendVerification(email)
}