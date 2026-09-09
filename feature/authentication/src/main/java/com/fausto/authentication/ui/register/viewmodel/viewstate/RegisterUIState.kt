package com.fausto.authentication.ui.register.viewmodel.viewstate

import com.fausto.common.state.FormState
import com.fausto.common.state.TimerState

data class RegisterUIState(
    val isLoading: Boolean = false,
    val isRegisteredSuccess: Boolean = false,
    val successMessageId: Int? = null,
    val errorMessageId: Int? = null,
    val emailInput: String = "",
    val passwordInput: String = "",
    val confirmPasswordInput: String = "",
    val isPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false,
    val isResendingAvailable: Boolean = false,
    val timerState: TimerState = TimerState(),
    val formState: FormState = FormState(),
)