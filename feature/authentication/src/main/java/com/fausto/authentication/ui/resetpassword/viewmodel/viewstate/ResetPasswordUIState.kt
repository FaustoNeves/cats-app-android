package com.fausto.authentication.ui.resetpassword.viewmodel.viewstate

data class ResetPasswordUIState(
    val isLoading: Boolean = false,
    val passwordInput: String = "",
    val confirmPasswordInput: String = "",
    val isPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false,
    val successMessage: String? = null,
    val errorMessage: String? = null,
)

sealed interface ResetPasswordUIChannel {
    data class DisplayResetPasswordNotification(val message: String) : ResetPasswordUIChannel
}