package com.fausto.authentication.data.repository

import com.fausto.authentication.data.dto.request.ResetPasswordDTO
import com.fausto.authentication.data.dto.request.UserDTO
import com.fausto.authentication.data.mapper.toModel
import com.fausto.authentication.data.service.AuthenticationService
import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.model.VerificationModel
import com.fausto.authentication.domain.repository.AuthenticationRepository
import com.fausto.common.result.ResultWrapper
import com.fausto.network.cats.apihelper.requireBody
import com.fausto.network.cats.apihelper.safeApiCall
import javax.inject.Inject

class AuthenticationRepositoryImpl @Inject constructor(private val authenticationService: AuthenticationService) :
    AuthenticationRepository {
    override suspend fun register(
        email: String, password: String
    ): ResultWrapper<VerificationModel> {
        return safeApiCall(apiCall = {
            authenticationService.register(
                UserDTO(
                    email = email, password = password
                )
            ).requireBody().toModel()
        })
    }

    override suspend fun login(email: String, password: String): ResultWrapper<LoginModel> {
        return safeApiCall(apiCall = {
            authenticationService.login(
                UserDTO(email = email, password = password)
            ).requireBody().toModel()
        })
    }

    override suspend fun resendVerification(email: String): ResultWrapper<VerificationModel> {
        return safeApiCall(apiCall = {
            authenticationService.resendVerification(UserDTO(email = email)).requireBody().toModel()
        })
    }

    override suspend fun forgotPassword(email: String): ResultWrapper<VerificationModel> {
        return safeApiCall(apiCall = {
            authenticationService.forgotPassword(UserDTO(email = email)).requireBody().toModel()
        })
    }

    override suspend fun resetPassword(
        token: String, newPassword: String
    ): ResultWrapper<VerificationModel> {
        return safeApiCall(apiCall = {
            authenticationService.resetPassword(
                ResetPasswordDTO(
                    token = token, newPassword = newPassword
                )
            ).requireBody().toModel()
        })
    }
}