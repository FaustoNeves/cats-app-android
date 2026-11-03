package com.fausto.persistence.repository

import com.fausto.cryptography.repository.EncryptionManagerRepositoryImpl
import com.fausto.datastore.repository.DataStorePreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenRepositoryImpl @Inject constructor(
    private val dataStorePreferencesRepository: DataStorePreferencesRepository,
    private val encryption: EncryptionManagerRepositoryImpl
) : TokenRepository {

    init {
        dataStorePreferencesRepository.setStringKey("access_token")
    }

    private val _tokenFlow = MutableStateFlow<String?>(null)

    override val authStateFlow: Flow<AuthState> =
        dataStorePreferencesRepository.stringData().map { preferences ->
            if (preferences?.isNotBlank() == true) {
                _tokenFlow.value = preferences.let { encryptedAccessToken ->
                    encryption.decrypt(
                        encryptedAccessToken
                    )
                }
                AuthState.Authenticated
            } else AuthState.Unauthenticated
        }

    override suspend fun saveToken(token: String) {
        _tokenFlow.value = token
        dataStorePreferencesRepository.saveStringValue(
            value = encryption.encrypt(token)
        )
    }

    override suspend fun clearToken() {
        _tokenFlow.value = null
        dataStorePreferencesRepository.remove()
    }

    override fun token() = _tokenFlow.value
}

sealed interface AuthState {
    data object Authenticated : AuthState
    data object Unauthenticated : AuthState
}