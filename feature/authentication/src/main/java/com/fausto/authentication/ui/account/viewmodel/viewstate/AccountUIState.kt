package com.fausto.authentication.ui.account.viewmodel.viewstate

import com.fausto.common.state.FormState
import kotlinx.coroutines.channels.Channel

data class AccountUIState(
    val isLoading: Boolean = false,
    var errorMessage: String = "",
    val errorType: AccountErrorType? = null,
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
    val isSessionExpired: Boolean = false,
    val accountUIChannel: Channel<AccountUIChannel> = Channel()
)

enum class AccountErrorType {
    TOKEN_EXPIRED, USER_NOT_FOUND
}

sealed interface AccountUIChannel {
    object NavigateToLoginScreen : AccountUIChannel
}