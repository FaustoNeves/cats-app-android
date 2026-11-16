package com.fausto.cats.ui.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.cats.ui.viewmodel.viewstate.MainUIChannel
import com.fausto.cats.ui.viewmodel.viewstate.MainUIState
import com.fausto.deeplink.isInvalidDeepLink
import com.fausto.deeplink.isOAuthDeepLink
import com.fausto.persistence.repository.AuthState
import com.fausto.persistence.repository.TokenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.uuid.Uuid

@HiltViewModel
class MainViewModel @Inject constructor(
    tokenRepository: TokenRepository
) : ViewModel() {

    private val authUIState = tokenRepository.authStateFlow
    private val _mainUIState = MutableStateFlow(MainUIState())
    val mainUIState: StateFlow<MainUIState> = _mainUIState

    init {
        isAuthenticated()
    }

    fun isAuthenticated() = viewModelScope.launch {
        authUIState.collectLatest { authState ->
            when (authState) {
                AuthState.Authenticated -> _mainUIState.update {
                    it.copy(isAuthenticated = true)
                }

                AuthState.Unauthenticated -> _mainUIState.update {
                    it.copy(isAuthenticated = false)
                }
            }
        }
    }

    fun handleIncomingIntent(deepLinkUri: Uri?) {
        deepLinkUri?.let { uri ->
            viewModelScope.launch {
                if (isInvalidDeepLink(uri)) _mainUIState.value.mainUIChannel.send(MainUIChannel.InvalidDeepLink)
                else if (isOAuthDeepLink(uri)) {

                } else {
                    _mainUIState.update { it.copy(deepLinkUri = uri) }
                    _mainUIState.value.mainUIChannel.send(MainUIChannel.ValidDeepLink)
                }
            }
        }
    }
}