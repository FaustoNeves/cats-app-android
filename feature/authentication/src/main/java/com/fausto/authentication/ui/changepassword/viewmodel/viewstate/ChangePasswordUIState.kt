package com.fausto.authentication.ui.changepassword.viewmodel.viewstate

import com.fausto.common.state.FormState
import com.fausto.common.state.TimerState
import kotlinx.coroutines.channels.Channel

data class ChangePasswordUIState(
    val isLoading: Boolean = false,
    val successMessageId: Int? = null,
    val errorType: AccountErrorType? = null,
    val errorMessageId: Int? = null,
    val errorDialogVisible: Boolean = false,
    val currentPasswordInput: String = "",
    val isCurrentPasswordVisible: Boolean = false,
    val newPasswordInput: String = "",
    val isNewPasswordVisible: Boolean = false,
    val confirmNewPasswordInput: String = "",
    val isConfirmNewPasswordVisible: Boolean = false,
    val changePasswordUIChannel: Channel<ChangePasswordUIChannel> = Channel(),
    val timerState: TimerState = TimerState(),
    val formState: FormState = FormState()
)

enum class AccountErrorType {
    TOKEN_EXPIRED, USER_NOT_FOUND, INVALID_PASSWORD, VALIDATION_ERROR, PASSWORD_MISMATCH
}

sealed interface ChangePasswordUIChannel {
    data object NavigateToAccountScreen : ChangePasswordUIChannel
}