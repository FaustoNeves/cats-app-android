package com.fausto.authentication.ui.account.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountRedirectionUIChannel
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIState
import com.fausto.persistence.repository.TokenRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val tokenRepository: TokenRepository
) : ViewModel() {

    private val _accountUIState = MutableStateFlow(AccountUIState())
    val accountUIState: StateFlow<AccountUIState> = _accountUIState

    private val _accountRedirectionUIChannel = Channel<AccountRedirectionUIChannel>()
    val accountRedirectionUIChannel = _accountRedirectionUIChannel

    fun logout() {
        viewModelScope.launch {
            tokenRepository.clearToken()
            _accountRedirectionUIChannel.send(AccountRedirectionUIChannel.NavigateToLoginScreen)
        }
    }
}