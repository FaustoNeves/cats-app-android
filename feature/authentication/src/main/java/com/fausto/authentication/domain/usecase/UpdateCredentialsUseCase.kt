package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface UpdateCredentialsUseCase {
    suspend fun updateCredentials(
        currentPassword: String, newEmail: String?, newPassword: String?
    ): ResultWrapper<UpdateCredentialsModel>
}

class UpdateCredentialsUseCaseImpl @Inject constructor(private val repository: AuthenticationRepository) :
    UpdateCredentialsUseCase {
    override suspend fun updateCredentials(
        currentPassword: String, newEmail: String?, newPassword: String?
    ): ResultWrapper<UpdateCredentialsModel> {
        return repository.updateCredentials(
            currentPassword = currentPassword, newEmail = newEmail, newPassword = newPassword
        )
    }
}