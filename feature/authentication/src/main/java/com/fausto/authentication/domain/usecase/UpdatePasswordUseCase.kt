package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface UpdatePasswordUseCase {
    suspend fun updatePassword(
        currentPassword: String?, newPassword: String?, confirmNewPassword: String?
    ): ResultWrapper<UpdateCredentialsModel>
}

class UpdatePasswordUseCaseImpl @Inject constructor(private val authenticationRepository: AuthenticationRepository) :
    UpdatePasswordUseCase {
    override suspend fun updatePassword(
        currentPassword: String?, newPassword: String?, confirmNewPassword: String?
    ): ResultWrapper<UpdateCredentialsModel> {
        return authenticationRepository.updatePassword(
            currentPassword = currentPassword,
            newPassword = newPassword,
            confirmNewPassword = confirmNewPassword
        )
    }
}