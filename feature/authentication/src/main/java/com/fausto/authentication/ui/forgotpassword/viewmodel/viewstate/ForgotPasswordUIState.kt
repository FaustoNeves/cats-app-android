package com.fausto.authentication.ui.forgotpassword.viewmodel.viewstate

import com.fausto.common.state.FormState

data class ForgotPasswordUIState(
    val isLoading: Boolean = false,
    var emailInput: String = "",
    var errorMessage: String? = null,
    var successMessage: String? = null,
    var cooldownLimit: Int = 5,
    var currentCooldown: Int = 5,
    var cooldownReset: Int = 0,
    var isSendPasswordResetEmailEnabled: Boolean = false,
    val formState: FormState = FormState()
)