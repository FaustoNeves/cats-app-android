package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface UpdateCredentialsUseCase {
    suspend fun updateCredentials(
        newEmail: String?,
        currentPassword: String,
        newPassword: String?,
        confirmNewPassword: String?,
    ): ResultWrapper<UpdateCredentialsModel>
}

class UpdateCredentialsUseCaseImpl @Inject constructor(private val repository: AuthenticationRepository) :
    UpdateCredentialsUseCase {
    override suspend fun updateCredentials(
        newEmail: String?,
        currentPassword: String,
        newPassword: String?,
        confirmNewPassword: String?
    ): ResultWrapper<UpdateCredentialsModel> {
        return repository.updateCredentials(
            newEmail = newEmail,
            currentPassword = currentPassword,
            newPassword = newPassword,
            confirmNewPassword = confirmNewPassword,
        )
    }
}