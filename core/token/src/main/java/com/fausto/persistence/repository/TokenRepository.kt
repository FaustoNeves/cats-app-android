package com.fausto.persistence.repository

import kotlinx.coroutines.flow.Flow

interface TokenRepository {
    fun accessToken(): String?
    suspend fun saveToken(token: String)
    suspend fun clearToken()
    val authStateFlow: Flow<AuthState>
}