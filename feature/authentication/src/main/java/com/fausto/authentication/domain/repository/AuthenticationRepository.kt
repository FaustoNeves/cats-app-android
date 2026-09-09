package com.fausto.authentication.domain.repository

import com.fausto.authentication.domain.model.AccessTokenModel
import com.fausto.authentication.domain.model.ForgotPasswordModel
import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.model.RegisterModel
import com.fausto.authentication.domain.model.ResendVerificationModel
import com.fausto.authentication.domain.model.ResetPasswordModel
import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.model.UserProfileModel
import com.fausto.common.result.ResultWrapper

interface AuthenticationRepository {

    suspend fun register(
        email: String, password: String, confirmPassword: String
    ): ResultWrapper<RegisterModel>

    suspend fun login(email: String, password: String): ResultWrapper<LoginModel>

    suspend fun resendVerification(email: String): ResultWrapper<ResendVerificationModel>

    suspend fun forgotPassword(email: String): ResultWrapper<ForgotPasswordModel>

    suspend fun resetPassword(
        token: String, newPassword: String, confirmPassword: String
    ): ResultWrapper<ResetPasswordModel>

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