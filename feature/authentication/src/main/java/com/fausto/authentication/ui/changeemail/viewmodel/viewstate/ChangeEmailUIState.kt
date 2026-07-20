package com.fausto.authentication.ui.changeemail.viewmodel.viewstate

import com.fausto.common.state.FormState

data class ChangeEmailUIState(
    val isLoading: Boolean = false,
    val successMessage: String? = null,
    val errorMessage: String? = null,
    val currentEmail: String = "",
    val emailInput: String = "",
    val passwordInput: String = "",
    val isPasswordVisible: Boolean = false,
    val formState: FormState = FormState(),
)