package com.fausto.authentication.ui.account.viewmodel.viewstate

import kotlinx.coroutines.channels.Channel

data class AccountUIState(
    val isLoading: Boolean = false,
    var errorMessage: String? = null,
    val isSuccess: Boolean? = null,
    val userEmail: String? = null,
    val userName: String? = null,
    val accountUIChannel: Channel<AccountUIChannel> = Channel()
)

sealed interface AccountUIChannel {
    object NavigateToLoginScreen : AccountUIChannel
}