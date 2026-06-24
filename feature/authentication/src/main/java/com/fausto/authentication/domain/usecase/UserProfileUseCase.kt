package com.fausto.authentication.domain.usecase

import com.fausto.authentication.domain.model.UserProfileModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import javax.inject.Inject

fun interface UserProfileUseCase {
    suspend fun userProfile(): ResultWrapper<UserProfileModel>
}

class UserProfileUseCaseImpl @Inject constructor(private val repository: AuthenticationRepository) :
    UserProfileUseCase {
    override suspend fun userProfile(): ResultWrapper<UserProfileModel> {
        return repository.userProfile()
    }
}