package com.fausto.authentication.ui.resetpassword.viewmodel.viewstate

import com.fausto.common.state.FormState
import com.fausto.common.state.TimerState
import kotlinx.coroutines.channels.Channel

data class ResetPasswordUIState(
    val isLoading: Boolean = false,
    val passwordInput: String = "",
    val confirmPasswordInput: String = "",
    val isPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false,
    val successMessage: String? = null,
    val errorMessage: String? = null,
    val resetPasswordUIChannel: Channel<ResetPasswordUIChannel> = Channel(),
    val timerState: TimerState = TimerState(),
    val formState: FormState = FormState(),
)

sealed interface ResetPasswordUIChannel {
    data object DisplayResetPasswordNotification : ResetPasswordUIChannel
}