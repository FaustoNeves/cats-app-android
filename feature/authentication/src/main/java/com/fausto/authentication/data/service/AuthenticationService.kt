package com.fausto.authentication.data.service

import com.fausto.authentication.data.dto.request.UpdateCredentialsRequestDTO
import com.fausto.authentication.data.dto.request.UserRequestDTO
import com.fausto.authentication.data.dto.response.LoginResponseDTO
import com.fausto.authentication.data.dto.response.UpdateCredentialsResponseDTO
import com.fausto.authentication.data.dto.response.VerificationResponseDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthenticationService {

    @POST("auth/register")
    suspend fun register(@Body userRequestDTO: UserRequestDTO): Response<VerificationResponseDTO>

    @POST("auth/login")
    suspend fun login(@Body userRequestDTO: UserRequestDTO): Response<LoginResponseDTO>

    @POST("auth/resend-verification")
    suspend fun resendVerification(@Body userRequestDTO: UserRequestDTO): Response<VerificationResponseDTO>

    @POST("auth/forgot-password")
    suspend fun forgotPassword(@Body userRequestDTO: UserRequestDTO): Response<VerificationResponseDTO>

    @POST("auth/update-credentials")
    suspend fun updateCredentials(@Body updateCredentialsDTO: UpdateCredentialsRequestDTO): Response<UpdateCredentialsResponseDTO>
}