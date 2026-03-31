package com.fausto.authentication.ui.register.viewmodel.viewstate

data class RegisterViewState(
    val isLoading: Boolean = false,
    val successMessage: String? = null,
    val error: RegisterViewStateError? = null
)

data class RegisterViewStateError(val code: String?, val errorMessage: String)
