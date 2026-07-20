package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface UpdateEmailUseCase {
    suspend fun updateCredentials(
        newEmail: String?,
        currentPassword: String,
        newPassword: String?,
        confirmNewPassword: String?,
    ): ResultWrapper<UpdateCredentialsModel>
}

class UpdateEmailUseCaseImpl @Inject constructor(private val repository: AuthenticationRepository) :
    UpdateEmailUseCase {
    override suspend fun updateCredentials(
        newEmail: String?,
        currentPassword: String,
        newPassword: String?,
        confirmNewPassword: String?
    ): ResultWrapper<UpdateCredentialsModel> {
        return repository.updateEmail(
            newEmail = newEmail,
            currentPassword = currentPassword,
        )
    }
}