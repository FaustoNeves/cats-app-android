package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface DeleteUserProfileUseCase {
    suspend fun deleteUserProfile(currentPassword: String): ResultWrapper<Unit>
}

class DeleteUserProfileUseCaseImpl @Inject constructor(val authenticationRepository: AuthenticationRepository) :
    DeleteUserProfileUseCase {
    override suspend fun deleteUserProfile(currentPassword: String): ResultWrapper<Unit> {
        return authenticationRepository.deleteUserProfile(currentPassword)
    }
}