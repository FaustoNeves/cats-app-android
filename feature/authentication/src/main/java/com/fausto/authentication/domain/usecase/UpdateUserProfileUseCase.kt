package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.UserProfileModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface UpdateUserProfileUseCase {
    suspend fun updateUserProfileUseCase(name: String): ResultWrapper<UserProfileModel>
}

class UpdateUserProfileUseCaseImpl @Inject constructor(val authenticationRepository: AuthenticationRepository) :
    UpdateUserProfileUseCase {
    override suspend fun updateUserProfileUseCase(name: String): ResultWrapper<UserProfileModel> {
        return authenticationRepository.updateUserProfile(name)
    }
}