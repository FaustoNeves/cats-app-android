package com.fausto.authentication.ui.account.viewmodel.viewstate

data class AccountUIState(
    val isLoading: Boolean = false,
    val authenticated: Boolean = false,
)

sealed interface AccountRedirectionUIState {
    object NavigateToLoginScreen : AccountRedirectionUIState
}