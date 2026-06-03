package com.fausto.persistence.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.fausto.persistence.cryptography.EncryptionManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>, private val encryption: EncryptionManager
) {
    companion object {
        val ACCESS_TOKEN_KEY = stringPreferencesKey("access_token")
    }

    val authStateFlow: Flow<AuthState> = dataStore.data.map { preferences ->
        if (preferences[ACCESS_TOKEN_KEY]?.isNotBlank() == true) {
            AuthState.Authenticated
        } else AuthState.Unauthenticated
    }

    suspend fun saveToken(token: String) {
        dataStore.edit { it[ACCESS_TOKEN_KEY] = encryption.encrypt(token) }
    }

    suspend fun clearToken() {
        dataStore.edit { it.remove(ACCESS_TOKEN_KEY) }
    }
}

sealed interface AuthState {
    data object Authenticated : AuthState
    data object Unauthenticated : AuthState
}