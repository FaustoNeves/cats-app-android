package com.fausto.authentication.ui.login.viewmodel.viewstate

import com.fausto.common.state.FormState
import kotlinx.coroutines.channels.Channel

data class LoginUIState(
    val isLoading: Boolean = false,
    val emailInput: String = "",
    val passwordInput: String = "",
    val isAuthenticated: Boolean = false,
    val errorMessageId: Int? = null,
    val isPasswordVisible: Boolean = false,
    val loginUIChannel: Channel<LoginUIChannel> = Channel(),
    val formState: FormState = FormState(),
)

sealed interface LoginUIChannel {
    object NavigateToAccountScreen : LoginUIChannel
    object DisplayAccountVerifiedSnackbar : LoginUIChannel

    object DisplayEmailChangeSuccessSnackbar : LoginUIChannel
    class OpenOAuthBrowser(val url: String) : LoginUIChannel
}