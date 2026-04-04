package com.fausto.authentication.ui.register.viewmodel.viewstate

data class RegisterUIState(
    val isLoading: Boolean = false,
    val isRegisteredSuccess: Boolean = false,
    val isResendVerificationSuccess: Boolean = false,
    val successMessage: String? = null,
    val error: RegisterUIStateError? = null,
    val emailInput: String = "",
    val passwordInput: String = "",
    val isPasswordVisible: Boolean = false,
    val resendEmailCooldown: Int = 3,
)

data class RegisterUIStateError(val code: String?, val errorMessage: String)
