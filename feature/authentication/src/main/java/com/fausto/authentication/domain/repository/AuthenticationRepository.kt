package com.fausto.authentication.domain.repository

import com.fausto.authentication.domain.model.AccessTokenModel
import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.model.MessageModel
import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.model.UserProfileModel
import com.fausto.common.result.ResultWrapper

interface AuthenticationRepository {

    suspend fun register(
        email: String, password: String, confirmPassword: String
    ): ResultWrapper<MessageModel>

    suspend fun login(email: String, password: String): ResultWrapper<LoginModel>

    suspend fun resendVerification(email: String): ResultWrapper<MessageModel>

    suspend fun forgotPassword(email: String): ResultWrapper<MessageModel>

    suspend fun resetPassword(
        token: String, newPassword: String, confirmPassword: String
    ): ResultWrapper<AccessTokenModel>

    suspend fun updateEmail(
        newEmail: String?,
        currentPassword: String,
    ): ResultWrapper<UpdateCredentialsModel>

    suspend fun updatePassword(
        currentPassword: String?, newPassword: String?, confirmNewPassword: String?
    ): ResultWrapper<UpdateCredentialsModel>

    suspend fun userProfile(): ResultWrapper<UserProfileModel>

    suspend fun updateUserProfile(name: String): ResultWrapper<UserProfileModel>

    suspend fun deleteUserProfile(currentPassword: String): ResultWrapper<Unit>
}