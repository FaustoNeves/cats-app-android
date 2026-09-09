package com.fausto.authentication.ui.forgotpassword.viewmodel.viewstate

import com.fausto.common.state.FormState
import com.fausto.common.state.TimerState

data class ForgotPasswordUIState(
    val isLoading: Boolean = false,
    var emailInput: String = "",
    var errorMessageId: Int? = null,
    var successMessageId: Int? = null,
    var isSendPasswordResetEmailEnabled: Boolean = false,
    val timerState: TimerState = TimerState(),
    val formState: FormState = FormState()
)