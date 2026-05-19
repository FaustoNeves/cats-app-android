package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.MessageModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface RegisterUseCase {
    suspend fun register(
        email: String,
        password: String,
        confirmPassword: String
    ): ResultWrapper<MessageModel>
}

class RegisterUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    RegisterUseCase {
    override suspend fun register(
        email: String, password: String, confirmPassword: String
    ): ResultWrapper<MessageModel> =
        authenticationRepository.register(email, password, confirmPassword)
}