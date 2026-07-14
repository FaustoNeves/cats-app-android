package com.fausto.authentication.ui.editaccount.viewmodel.viewstate

import com.fausto.common.state.FormState

data class EditAccountUIState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean? = null,
    val errorMessage: String = "",
    val currentEmail: String = "",
    val inputNewEmail: String = "",
    val inputCurrentPassword: String = "",
    val isCurrentPasswordVisible: Boolean = false,
    val inputNewPassword: String = "",
    val isNewPasswordVisible: Boolean = false,
    val formState: FormState = FormState(),
)
