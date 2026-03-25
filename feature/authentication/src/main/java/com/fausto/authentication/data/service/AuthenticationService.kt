package com.fausto.authentication.data.service

import com.fausto.authentication.data.dto.request.RegisterRequestDTO
import com.fausto.authentication.data.dto.response.RegisterResponseDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthenticationService {

    @POST("auth/register")
    suspend fun register(@Body requestBody: RegisterRequestDTO): Response<RegisterResponseDTO>
}