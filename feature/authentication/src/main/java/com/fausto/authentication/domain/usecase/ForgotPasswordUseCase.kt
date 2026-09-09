package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.ForgotPasswordModel
import com.fausto.authentication.domain.model.RegisterModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface ForgotPasswordUseCase {
    suspend fun forgotPassword(email: String): ResultWrapper<ForgotPasswordModel>
}

class ForgotPasswordUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    ForgotPasswordUseCase {
    override suspend fun forgotPassword(email: String): ResultWrapper<ForgotPasswordModel> =
        authenticationRepository.forgotPassword(email)
}