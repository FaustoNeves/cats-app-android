package com.fausto.authentication.ui.login.viewmodel.viewstate

data class LoginUIState(
    val isLoading: Boolean = false,
    val emailInput: String = "",
    val passwordInput: String = "",
    val successMessage: String? = null,
    val errorMessage: String? = null,
    val isPasswordVisible: Boolean = false,
)