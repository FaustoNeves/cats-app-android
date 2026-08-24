package com.fausto.authentication.ui.changeemail.viewmodel.viewstate

import com.fausto.common.state.FormState
import com.fausto.common.state.TimerState

data class ChangeEmailUIState(
    val isLoading: Boolean = false,
    val successMessage: String? = null,
    val errorType: AccountErrorType? = null,
    val errorMessage: String? = null,
    val errorDialogVisible: Boolean = false,
    val currentEmail: String = "",
    val emailInput: String = "",
    val passwordInput: String = "",
    val isPasswordVisible: Boolean = false,
    val requestAgainAvailable: Boolean = false,
    val timerState: TimerState = TimerState(),
    val formState: FormState = FormState(),
)

enum class AccountErrorType {
    TOKEN_EXPIRED, USER_NOT_FOUND, INVALID_PASSWORD, VALIDATION_ERROR
}