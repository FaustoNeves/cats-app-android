package com.fausto.authentication.data.service

import com.fausto.authentication.data.dto.request.ResetPasswordDTO
import com.fausto.authentication.data.dto.request.UserDTO
import com.fausto.authentication.data.dto.response.LoginResponseDTO
import com.fausto.authentication.data.dto.response.VerificationResponseDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthenticationService {

    @POST("auth/register")
    suspend fun register(@Body userDTO: UserDTO): Response<VerificationResponseDTO>

    @POST("auth/login")
    suspend fun login(@Body userDTO: UserDTO): Response<LoginResponseDTO>

    @POST("auth/resend-verification")
    suspend fun resendVerification(@Body userDTO: UserDTO): Response<VerificationResponseDTO>

    @POST("auth/forgot-password")
    suspend fun forgotPassword(@Body userDTO: UserDTO): Response<VerificationResponseDTO>

    @POST("auth/reset-password")
    suspend fun resetPassword(@Body resetPasswordDTO: ResetPasswordDTO): Response<VerificationResponseDTO>
}