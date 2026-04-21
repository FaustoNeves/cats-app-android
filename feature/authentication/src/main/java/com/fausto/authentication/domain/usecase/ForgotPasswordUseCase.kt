package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.VerificationModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface ForgotPasswordUseCase {
    suspend fun forgotPassword(email: String): ResultWrapper<VerificationModel>
}

class ForgotPasswordUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    ForgotPasswordUseCase {
    override suspend fun forgotPassword(email: String): ResultWrapper<VerificationModel> =
        authenticationRepository.forgotPassword(email)
}