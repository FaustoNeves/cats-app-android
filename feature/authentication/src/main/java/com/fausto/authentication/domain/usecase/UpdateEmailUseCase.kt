package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface UpdateEmailUseCase {
    suspend fun updateEmail(
        newEmail: String?,
        currentPassword: String,
    ): ResultWrapper<UpdateCredentialsModel>
}

class UpdateEmailUseCaseImpl @Inject constructor(private val repository: AuthenticationRepository) :
    UpdateEmailUseCase {
    override suspend fun updateEmail(
        newEmail: String?,
        currentPassword: String,
    ): ResultWrapper<UpdateCredentialsModel> {
        return repository.updateEmail(
            newEmail = newEmail,
            currentPassword = currentPassword,
        )
    }
}