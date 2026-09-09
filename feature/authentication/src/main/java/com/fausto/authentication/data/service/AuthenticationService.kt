package com.fausto.authentication.data.service

import com.fausto.authentication.data.dto.request.DeleteUserProfileRequestDTO
import com.fausto.authentication.data.dto.request.ResetPasswordRequestDTO
import com.fausto.authentication.data.dto.request.UpdateEmailRequestDTO
import com.fausto.authentication.data.dto.request.UpdatePasswordRequestDTO
import com.fausto.authentication.data.dto.request.UserProfileRequestDTO
import com.fausto.authentication.data.dto.request.UserRequestDTO
import com.fausto.authentication.data.dto.response.ForgotPasswordDTO
import com.fausto.authentication.data.dto.response.LoginResponseDTO
import com.fausto.authentication.data.dto.response.RegisterResponseDTO
import com.fausto.authentication.data.dto.response.ResendVerificationDTO
import com.fausto.authentication.data.dto.response.ResetPasswordDTO
import com.fausto.authentication.data.dto.response.UpdateCredentialsResponseDTO
import com.fausto.authentication.data.dto.response.UserProfileResponseDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.HTTP
import retrofit2.http.PATCH
import retrofit2.http.POST

interface AuthenticationService {

    @POST("auth/register")
    suspend fun register(@Body userRequestDTO: UserRequestDTO): Response<RegisterResponseDTO>

    @POST("auth/login")
    suspend fun login(@Body userRequestDTO: UserRequestDTO): Response<LoginResponseDTO>

    @POST("auth/resend-verification")
    suspend fun resendVerification(@Body userRequestDTO: UserRequestDTO): Response<ResendVerificationDTO>

    @POST("auth/forgot-password")
    suspend fun forgotPassword(@Body userRequestDTO: UserRequestDTO): Response<ForgotPasswordDTO>

    @POST("auth/reset-password")
    suspend fun resetPassword(@Body resetPasswordRequestDTO: ResetPasswordRequestDTO): Response<ResetPasswordDTO>

    @PATCH("auth/me/email")
    suspend fun updateEmail(@Body updateCredentialsDTO: UpdateEmailRequestDTO): Response<UpdateCredentialsResponseDTO>

    @PATCH("auth/me/password")
    suspend fun updatePassword(@Body updateCredentialsDTO: UpdatePasswordRequestDTO): Response<UpdateCredentialsResponseDTO>

    @GET("auth/me")
    suspend fun userProfile(): Response<UserProfileResponseDTO>

    @PATCH("auth/me")
    suspend fun updateUserProfile(@Body userProfileRequestDTO: UserProfileRequestDTO): Response<UserProfileResponseDTO>

    @HTTP(method = "DELETE", path = "auth/me", hasBody = true)
    suspend fun deleteUserProfile(@Body deleteUserProfileRequestDTO: DeleteUserProfileRequestDTO): Response<Unit>
}