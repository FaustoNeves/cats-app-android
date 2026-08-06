package com.fausto.authentication.ui.account.viewmodel.viewstate

import com.fausto.common.state.FormState
import kotlinx.coroutines.channels.Channel

data class AccountUIState(
    val isLoading: Boolean = false,
    val errorType: AccountErrorType? = null,
    var errorMessage: String? = null,
    var errorMessageInDialog: String? = null,
    var isDialogEnabled: Boolean = false,
    val isProfileAvailable: Boolean? = null,
    val isAccountDeleted: Boolean? = null,
    val accountDeletedCountdown: Int = 5,
    val accountDeletedCountdownEnd: Int = 0,
    val userEmail: String? = null,
    val userName: String? = null,
    val inputUserName: String = "",
    val inputPassword: String = "",
    val namingSetAlertDialogVisible: Boolean = false,
    val deleteAccountAlertDialogVisible: Boolean = false,
    val isPasswordVisible: Boolean = false,
    val accountUIChannel: Channel<AccountUIChannel> = Channel(),
    val formState: FormState = FormState(),
)

sealed interface AccountUIChannel {
    object DisplayEmailChangeSuccessSnackbar : AccountUIChannel
}

enum class AccountErrorType {
    TOKEN_EXPIRED, USER_NOT_FOUND
}