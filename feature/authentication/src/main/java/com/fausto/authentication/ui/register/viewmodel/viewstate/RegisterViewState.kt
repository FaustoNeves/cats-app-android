package com.fausto.authentication.ui.register.viewmodel.viewstate

sealed class RegisterViewState {
    data object Initial : RegisterViewState()
    data object Loading : RegisterViewState()
    data class Success(val successMessage: String) : RegisterViewState()
    data class Error(
        val errorMessage: String
    ) : RegisterViewState()
}