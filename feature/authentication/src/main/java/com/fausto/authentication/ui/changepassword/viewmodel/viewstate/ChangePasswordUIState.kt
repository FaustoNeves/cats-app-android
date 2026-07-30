package com.fausto.authentication.ui.changepassword.viewmodel.viewstate

import com.fausto.common.state.FormState
import com.fausto.common.state.TimerState

data class ChangePasswordUIState(
    val isLoading: Boolean = false,
    val successMessage: String? = null,
    val errorMessage: String? = null,
    val errorDialogVisible: Boolean = false,
    val currentPasswordInput: String = "",
    val isCurrentPasswordVisible: Boolean = false,
    val newPasswordInput: String = "",
    val isNewPasswordVisible: Boolean = false,
    val confirmNewPasswordInput: String = "",
    val isConfirmNewPasswordVisible: Boolean = false,
    val timerState: TimerState = TimerState(),
    val formState: FormState = FormState()
)
