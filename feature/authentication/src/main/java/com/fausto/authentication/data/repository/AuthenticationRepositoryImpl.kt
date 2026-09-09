package com.fausto.authentication.data.repository

import com.fausto.authentication.data.dto.request.DeleteUserProfileRequestDTO
import com.fausto.authentication.data.dto.request.ResetPasswordRequestDTO
import com.fausto.authentication.data.dto.request.UpdateEmailRequestDTO
import com.fausto.authentication.data.dto.request.UpdatePasswordRequestDTO
import com.fausto.authentication.data.dto.request.UserProfileRequestDTO
import com.fausto.authentication.data.dto.request.UserRequestDTO
import com.fausto.authentication.data.mapper.toModel
import com.fausto.authentication.data.service.AuthenticationService
import com.fausto.authentication.domain.model.AccessTokenModel
import com.fausto.authentication.domain.model.ForgotPasswordModel
import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.model.RegisterModel
import com.fausto.authentication.domain.model.ResendVerificationModel
import com.fausto.authentication.domain.model.ResetPasswordModel
import com.fausto.authentication.domain.model.UpdateCredentialsModel
import com.fausto.authentication.domain.model.UserProfileModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import com.fausto.network.cats.apihelper.isRequestSuccessful
import com.fausto.network.cats.apihelper.safeApiCall
import com.fausto.network.cats.apihelper.validateRequestAndFetchBody
import javax.inject.Inject

class AuthenticationRepositoryImpl @Inject constructor(private val authenticationService: AuthenticationService) :
    AuthenticationRepository {
    override suspend fun register(
        email: String, password: String, confirmPassword: String
    ): ResultWrapper<RegisterModel> {
        return safeApiCall(apiCall = {
            authenticationService.register(
                UserRequestDTO(
                    email = email, password = password, confirmPassword = confirmPassword
                )
            ).validateRequestAndFetchBody().toModel()
        })
    }

    override suspend fun login(email: String, password: String): ResultWrapper<LoginModel> {
        return safeApiCall(apiCall = {
            authenticationService.login(
                UserRequestDTO(email = email, password = password)
            ).validateRequestAndFetchBody().toModel()
        })
    }

    override suspend fun resendVerification(email: String): ResultWrapper<ResendVerificationModel> {
        return safeApiCall(apiCall = {
            authenticationService.resendVerification(UserRequestDTO(email = email))
                .validateRequestAndFetchBody().toModel()
        })
    }

    override suspend fun forgotPassword(email: String): ResultWrapper<ForgotPasswordModel> {
        return safeApiCall(apiCall = {
            authenticationService.forgotPassword(UserRequestDTO(email = email))
                .validateRequestAndFetchBody().toModel()
        })
    }

    override suspend fun resetPassword(
        token: String, newPassword: String, confirmPassword: String
    ): ResultWrapper<ResetPasswordModel> {
        return safeApiCall(
            apiCall = {
                authenticationService.resetPassword(
                    ResetPasswordRequestDTO(
                        token = token, password = newPassword, confirmPassword = confirmPassword
                    )
                ).validateRequestAndFetchBody().toModel()
            })
    }

    override suspend fun updateEmail(
        newEmail: String?,
        currentPassword: String,
    ): ResultWrapper<UpdateCredentialsModel> {
        return safeApiCall(apiCall = {
            authenticationService.updateEmail(
                UpdateEmailRequestDTO(
                    newEmail = newEmail,
                    currentPassword = currentPassword,
                )
            ).validateRequestAndFetchBody().toModel()
        })
    }

    override suspend fun updatePassword(
        currentPassword: String?, newPassword: String?, confirmNewPassword: String?
    ): ResultWrapper<UpdateCredentialsModel> {
        return safeApiCall(apiCall = {
            authenticationService.updatePassword(
                updateCredentialsDTO = UpdatePasswordRequestDTO(
                    currentPassword = currentPassword,
                    newPassword = newPassword,
                    confirmNewPassword = confirmNewPassword,
                )
            ).validateRequestAndFetchBody().toModel()
        })
    }

    override suspend fun userProfile(): ResultWrapper<UserProfileModel> {
        return safeApiCall(apiCall = {
            authenticationService.userProfile().validateRequestAndFetchBody().toModel()
        })
    }

    override suspend fun updateUserProfile(name: String): ResultWrapper<UserProfileModel> {
        return safeApiCall(apiCall = {
            authenticationService.updateUserProfile(
                UserProfileRequestDTO(
                    name = name,
                )
            ).validateRequestAndFetchBody().toModel()
        })
    }

    override suspend fun deleteUserProfile(currentPassword: String): ResultWrapper<Unit> {
        return safeApiCall(apiCall = {
            authenticationService.deleteUserProfile(DeleteUserProfileRequestDTO(currentPassword = currentPassword))
                .isRequestSuccessful()
        })
    }
}