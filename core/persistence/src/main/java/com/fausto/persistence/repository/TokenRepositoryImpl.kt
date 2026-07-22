package com.fausto.persistence.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.fausto.persistence.cryptography.EncryptionManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>, private val encryption: EncryptionManager
) : TokenRepository {

    companion object {
        val ACCESS_TOKEN_KEY = stringPreferencesKey("access_token")
    }

    private val _tokenFlow = MutableStateFlow<String?>(null)

    override val authStateFlow: Flow<AuthState> = dataStore.data.map { preferences ->
        if (preferences[ACCESS_TOKEN_KEY]?.isNotBlank() == true) {
            _tokenFlow.value = preferences[ACCESS_TOKEN_KEY]?.let { encryptedAccessToken ->
                encryption.decrypt(
                    encryptedAccessToken
                )
            }
            AuthState.Authenticated
        } else AuthState.Unauthenticated

    }

    override suspend fun saveToken(token: String) {
        _tokenFlow.value = token
        dataStore.edit { it[ACCESS_TOKEN_KEY] = encryption.encrypt(token) }
    }

    override suspend fun clearToken() {
        _tokenFlow.value = null
        dataStore.edit { it.remove(ACCESS_TOKEN_KEY) }
    }

    override fun token() = _tokenFlow.value
}

sealed interface AuthState {
    data object Authenticated : AuthState
    data object Unauthenticated : AuthState
}