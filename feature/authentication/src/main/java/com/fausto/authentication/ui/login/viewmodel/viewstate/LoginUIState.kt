package com.fausto.authentication.ui.login.viewmodel.viewstate

import com.fausto.common.state.FormState

data class LoginUIState(
    val isLoading: Boolean = false,
    val emailInput: String = "",
    val passwordInput: String = "",
    val isAuthenticated: Boolean = false,
    val errorMessage: String? = null,
    val isPasswordVisible: Boolean = false,
    val formState: FormState = FormState()
)

sealed interface LoginRedirectionUIState {
    object NavigateToAccountScreen : LoginRedirectionUIState
}