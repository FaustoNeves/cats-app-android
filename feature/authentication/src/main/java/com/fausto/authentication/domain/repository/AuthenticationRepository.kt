package com.fausto.authentication.domain.repository

import com.fausto.authentication.domain.model.LoginModel
import com.fausto.authentication.domain.model.VerificationModel
import com.fausto.common.result.ResultWrapper

interface AuthenticationRepository {
    suspend fun register(email: String, password: String): ResultWrapper<VerificationModel>
    suspend fun login(email: String, password: String): ResultWrapper<LoginModel>
    suspend fun resendVerification(email: String): ResultWrapper<VerificationModel>
    suspend fun forgotPassword(email: String): ResultWrapper<VerificationModel>
    suspend fun resetPassword(token: String, newPassword: String): ResultWrapper<VerificationModel>
}