package com.fausto.authentication.ui.changepassword.viewmodel.viewstate

import com.fausto.common.state.FormState

data class ChangePasswordUIState(
    val isLoading: Boolean = false,
    val successMessage: String? = null,
    val formState: FormState = FormState()
)
