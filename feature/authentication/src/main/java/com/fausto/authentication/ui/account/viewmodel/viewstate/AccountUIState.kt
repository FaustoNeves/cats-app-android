package com.fausto.authentication.ui.account.viewmodel.viewstate

import com.fausto.common.state.FormState

data class AccountUIState(
    val isLoading: Boolean = false,
    val errorType: AccountErrorType? = null,
    var errorMessage: String = "",
    var errorMessageInDialog: String? = null,
    var isDialogDisabled: Boolean = false,
    val isProfileAvailable: Boolean? = null,
    val isAccountDeleted: Boolean? = null,
    val accountDeletedCountdown: Int = 5,
    val accountDeletedCountdownEnd: Int = 0,
    val userEmail: String? = null,
    val userName: String? = null,
    val inputUserName: String = "",
    val inputPassword: String = "",
    val alertDialogForNamingSetState: Boolean = false,
    val alertDialogForDeleteAccountState: Boolean = false,
    val isPasswordVisible: Boolean = false,
    val formState: FormState = FormState(),
)

enum class AccountErrorType {
    TOKEN_EXPIRED, USER_NOT_FOUND
}