package com.fausto.authentication.domain.repository

interface AuthenticationRepository {
    suspend fun register(registerRequest)
}