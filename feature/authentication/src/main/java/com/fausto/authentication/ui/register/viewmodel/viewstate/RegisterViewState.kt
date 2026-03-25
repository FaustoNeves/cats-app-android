package com.fausto.authentication.ui.register.viewmodel.viewstate

sealed class RegisterViewState {
    data object Loading : RegisterViewState()
    data object Success : RegisterViewState()
    data class Error(
        val errorMessage: String
    ) : RegisterViewState()
}