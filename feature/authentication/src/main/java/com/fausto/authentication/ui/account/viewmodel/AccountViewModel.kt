package com.fausto.authentication.ui.account.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountRedirectionUIState
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIState
import com.fausto.persistence.repository.AuthState
import com.fausto.persistence.repository.TokenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val tokenRepository: TokenRepository
) : ViewModel() {

    private val _accountUIState = MutableStateFlow(AccountUIState())
    val accountUIState: StateFlow<AccountUIState> = _accountUIState
    private val _authUIState = tokenRepository.authStateFlow

    private val _accountRedirectionUIState = Channel<AccountRedirectionUIState>()
    val accountRedirectionUIState = _accountRedirectionUIState.receiveAsFlow()

    init {
        viewModelScope.launch {
            _accountUIState.update { it.copy(isLoading = true) }
            _authUIState.collect { state ->
                when (state) {
                    AuthState.Authenticated -> {
                        _accountUIState.update { it.copy(isLoading = false, authenticated = true) }
                    }

                    AuthState.Unauthenticated -> {
                        _accountUIState.update { it.copy(isLoading = false, authenticated = false) }
                        _accountRedirectionUIState.send(AccountRedirectionUIState.NavigateToLoginScreen)
                    }
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            tokenRepository.clearToken()
        }
    }
}