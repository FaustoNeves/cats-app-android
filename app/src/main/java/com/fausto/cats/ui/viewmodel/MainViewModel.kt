package com.fausto.cats.ui.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.cats.ui.viewmodel.viewstate.MainUIChannel
import com.fausto.cats.ui.viewmodel.viewstate.MainUIState
import com.fausto.common.result.ResultWrapper
import com.fausto.deeplink.DeepLinkMatcher
import com.fausto.deeplink.matchDeepLink
import com.fausto.oauth.domain.usecase.TokenExchangeUseCase
import com.fausto.persistence.repository.AuthState
import com.fausto.persistence.repository.TokenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val tokenRepository: TokenRepository,
    private val tokenExchangeUseCase: TokenExchangeUseCase
) : ViewModel() {

    private val authUIState = tokenRepository.authStateFlow
    private val _mainUIState = MutableStateFlow(MainUIState())
    val mainUIState: StateFlow<MainUIState> = _mainUIState

    init {
        isAuthenticated()
    }

    private fun isAuthenticated() = viewModelScope.launch {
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
                if (matchDeepLink(uri) == DeepLinkMatcher.INVALID_DEEP_LINK_SEGMENT) {
                    _mainUIState.value.mainUIChannel.send(MainUIChannel.InvalidDeepLink)
                } else if (matchDeepLink(uri) == DeepLinkMatcher.AUTHORIZATION_CODE_FLOW_DEEP_LINK_SEGMENT) {
                    requestAccessCode(uri)
                } else {
                    _mainUIState.update { it.copy(deepLinkUri = uri) }
                    _mainUIState.value.mainUIChannel.send(MainUIChannel.ValidDeepLink)
                }
            }
        }
    }

    private fun requestAccessCode(uri: Uri) {
        val authorizationCode: String? = uri.getQueryParameter("code")
        val state: String? = uri.getQueryParameter("state")
        viewModelScope.launch {
            when (val response = tokenExchangeUseCase.tokenExchange(
                authorizationCode = authorizationCode, state = state
            )) {
                is ResultWrapper.Success -> {
//                    _loginUIState.update { it.copy(emailInput = "SUCCESSOW!") }
                }

                is ResultWrapper.Error -> {
//                    _loginUIState.update { it.copy(errorMessageId = response.messageId) }
                }
            }
        }
    }

}