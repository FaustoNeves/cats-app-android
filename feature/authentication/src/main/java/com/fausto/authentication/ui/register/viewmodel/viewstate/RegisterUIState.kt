package com.fausto.authentication.ui.register.viewmodel.viewstate

import com.fausto.common.state.FormState

data class RegisterUIState(
    val isLoading: Boolean = false,
    val isRegisteredSuccess: Boolean = false,
    val successMessage: String? = null,
    val errorMessage: String? = null,
    val emailInput: String = "",
    val passwordInput: String = "",
    val confirmPasswordInput: String = "",
    val isPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false,
    val resendVerificationUIState: ResendVerificationUIState = ResendVerificationUIState(),
    val formState: FormState = FormState(),
)

data class ResendVerificationUIState(
    val resendVerificationCooldown: Int = RESEND_VERIFICATION_COOLDOWN,
    val resendVerificationStartsAt: Int = RESEND_VERIFICATION_STARTS_AT,
    val isResendingInProgress: Boolean = true,
)

const val RESEND_VERIFICATION_COOLDOWN = 5
const val RESEND_VERIFICATION_STARTS_AT = 0