package com.fausto.authentication.ui.account.viewmodel.viewstate

data class AccountUIState(
    val isLoading: Boolean = false,
)

sealed interface AccountRedirectionUIChannel {
    object NavigateToLoginScreen : AccountRedirectionUIChannel
}