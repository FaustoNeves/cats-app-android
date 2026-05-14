package com.fausto.authentication.ui.register.viewmodel.viewstate

data class RegisterUIState(
    val isLoading: Boolean = false,
    val isRegisteredSuccess: Boolean = false,
    val successMessage: String? = null,
    val error: RegisterUIStateError? = null,
    val emailInput: String = "",
    val passwordInput: String = "",
    val confirmPasswordInput: String = "",
    val isPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false,
    val resendVerificationUIState: ResendVerificationUIState = ResendVerificationUIState(),
)

data class RegisterUIStateError(val code: String?, val errorMessage: String)

data class ResendVerificationUIState(
    val isResendingInProgress: Boolean = true,
    val resendVerificationCooldown: Int = RESEND_VERIFICATION_COOLDOWN,
    val resendVerificationStartsAt: Int = RESEND_VERIFICATION_STARTS_AT
)

const val RESEND_VERIFICATION_COOLDOWN = 5
const val RESEND_VERIFICATION_STARTS_AT = 0