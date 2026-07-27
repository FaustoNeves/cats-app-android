package com.fausto.authentication.ui.account.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountErrorType
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIState
import com.fausto.common.constants.CURRENT_PASSWORD_FIELD
import com.fausto.common.constants.NAME_FIELD
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.ProfileAvatar
import com.fausto.designsystem.components.RegularDialog
import com.fausto.designsystem.components.SectionCard
import com.fausto.designsystem.components.TextFieldDialog
import com.fausto.texts.R

@Composable
internal fun AccountScreen(
    modifier: Modifier = Modifier,
    uiState: AccountUIState,
    onNavigateToLoginScreen: () -> Unit,
    onEditAccount: (String) -> Unit,
    onDeleteAccount: () -> Unit,
    onBackButtonAction: () -> Unit,
    updateNameInput: (String) -> Unit,
    clearNameInput: () -> Unit,
    updateConfirmPasswordInput: (String) -> Unit,
    clearPasswordInput: () -> Unit,
    setShowAlertDialogForNamingSetState: () -> Unit,
    setShowDialogForDeleteAccountState: () -> Unit,
    togglePasswordVisibility: () -> Unit,
    onUpdateUserProfile: () -> Unit,
) {
    Column(modifier = modifier.padding(8.dp)) {
        Spacer(modifier = Modifier.height(24.dp))
        IconBackButton(backButtonAction = onBackButtonAction)
        if (uiState.isProfileAvailable == true) uiState.userEmail?.let {
            ProfileAvailableState(
                setShowAlertDialogForNamingSetState = setShowAlertDialogForNamingSetState,
                setShowDialogForDeleteAccountState = setShowDialogForDeleteAccountState,
                onLogout = onNavigateToLoginScreen,
                onEditAccount = onEditAccount,
                userEmail = it,
                userName = uiState.userName,
            )
        }
        if (uiState.isAccountDeleted == true) AccountDeleteSuccessState(uiState.accountDeletedCountdown)
        if (uiState.alertDialogForNamingSetState) {
            ShowAlertDialogForNamingSet(
                inputUserName = uiState.inputUserName,
                updateNameInput = updateNameInput,
                onUpdateUserProfile = onUpdateUserProfile,
                setShowDialogState = {
                    setShowAlertDialogForNamingSetState()
                    clearNameInput()
                },
                supportingText = uiState.formState.getErrorMessage(field = NAME_FIELD),
                errorMessage = uiState.errorMessageInDialog,
                isContentDisabled = uiState.isDialogDisabled,
            )
        }
        if (uiState.alertDialogForDeleteAccountState) {
            ShowDialogForDeleteAccount(
                setShowDialogState = {
                    setShowDialogForDeleteAccountState()
                    clearPasswordInput()
                },
                inputConfirmPassword = uiState.inputPassword,
                updateConfirmPasswordInput = updateConfirmPasswordInput,
                isPasswordVisible = uiState.isPasswordVisible,
                togglePasswordVisibility = togglePasswordVisibility,
                onDeleteAccount = onDeleteAccount,
                supportingText = uiState.formState.getErrorMessage(field = CURRENT_PASSWORD_FIELD),
                errorMessage = uiState.errorMessageInDialog,
                isContentDisabled = uiState.isDialogDisabled,
            )
        }
        if (uiState.errorMessage.isNotEmpty()) ErrorState(
            onNavigateToLoginScreen,
            uiState.errorMessage,
            uiState.errorType,
        )
        if (uiState.isLoading) LoadingState()
    }
}

@Composable
private fun LoadingState() {
    IndeterminateCircularIndicator()
}

@Composable
private fun AccountDeleteSuccessState(accountDeletedCountdown: Int) {
    Spacer(modifier = Modifier.height(24.dp))
    Text(stringResource(R.string.account_deleted))
    Text(stringResource(R.string.account_deleted_countdown, accountDeletedCountdown.toString()))
}

@Composable
private fun ProfileAvailableState(
    setShowAlertDialogForNamingSetState: () -> Unit,
    setShowDialogForDeleteAccountState: () -> Unit,
    onLogout: () -> Unit,
    onEditAccount: (String) -> Unit,
    userEmail: String,
    userName: String?,
) {
    Spacer(modifier = Modifier.height(18.dp))
    if (userName != null) {
        ProfileAvatar(
            name = userName,
            imageUrl = null,
            onEditClick = { setShowAlertDialogForNamingSetState() })
    } else {
        Text(modifier = Modifier.clickable {
            setShowAlertDialogForNamingSetState()
        }, text = stringResource(R.string.account_provide_name))
    }
    Spacer(modifier = Modifier.height(24.dp))
    SectionItems(userEmail, onLogout, onEditAccount, setShowDialogForDeleteAccountState)
}

@Composable
private fun SectionItems(
    userEmail: String,
    onLogout: () -> Unit,
    onEditAccount: (String) -> Unit,
    setShowDialogForDeleteAccountState: () -> Unit,
) {
    SectionCard(
        onClick = { onEditAccount(userEmail) },
        primaryIcon = Icons.Outlined.Edit,
        primaryIconContentDescription = stringResource(R.string.account_edit_icon_content_description),
        secondaryIcon = Icons.Outlined.ChevronRight,
        secondaryIconContentDescription = stringResource(R.string.edit_forward_navigation_account_icon),
        description = stringResource(R.string.account_edit_description)
    )
    Spacer(modifier = Modifier.height(18.dp))
    SectionCard(
        onClick = onLogout,
        primaryIcon = Icons.AutoMirrored.Outlined.Logout,
        primaryIconContentDescription = stringResource(R.string.account_logout_icon_content_description),
        secondaryIcon = Icons.Outlined.ChevronRight,
        secondaryIconContentDescription = stringResource(R.string.edit_forward_navigation_account_icon),
        description = stringResource(R.string.account_logout_description)
    )
    Spacer(modifier = Modifier.height(18.dp))
    SectionCard(
        onClick = setShowDialogForDeleteAccountState,
        primaryIcon = Icons.Outlined.Delete,
        primaryIconContentDescription = stringResource(R.string.account_delete_icon_content_description),
        secondaryIcon = Icons.Outlined.Clear,
        secondaryIconContentDescription = stringResource(R.string.account_delete),
        description = stringResource(R.string.account_delete),
        contentColor = Color.Red,
    )
}

@Composable
private fun ShowAlertDialogForNamingSet(
    inputUserName: String,
    updateNameInput: (String) -> Unit,
    onUpdateUserProfile: () -> Unit,
    setShowDialogState: () -> Unit,
    supportingText: String?,
    errorMessage: String? = null,
    isContentDisabled: Boolean = false,
) {
    TextFieldDialog(
        onDismissRequest = setShowDialogState,
        userInput = inputUserName,
        updateUserInput = { updateNameInput(it) },
        message = stringResource(R.string.account_insert_name),
        confirmButtonAction = onUpdateUserProfile,
        dismissButtonAction = setShowDialogState,
        supportingText = supportingText,
        errorMessage = errorMessage,
        isContentDisabled = isContentDisabled
    )
}

@Composable
private fun ShowDialogForDeleteAccount(
    setShowDialogState: () -> Unit,
    inputConfirmPassword: String,
    updateConfirmPasswordInput: (String) -> Unit,
    isPasswordVisible: Boolean,
    togglePasswordVisibility: () -> Unit,
    onDeleteAccount: () -> Unit,
    supportingText: String?,
    errorMessage: String? = null,
    isContentDisabled: Boolean = false,
) {
    TextFieldDialog(
        onDismissRequest = setShowDialogState,
        userInput = inputConfirmPassword,
        updateUserInput = { updateConfirmPasswordInput(it) },
        message = stringResource(R.string.account_confirm_password_to_delete),
        confirmButtonAction = onDeleteAccount,
        dismissButtonAction = setShowDialogState,
        supportingText = supportingText,
        isPasswordTextField = true,
        isPasswordVisible = isPasswordVisible,
        togglePasswordVisibility = togglePasswordVisibility,
        errorMessage = errorMessage,
        isContentDisabled = isContentDisabled
    )
}

@Composable
private fun ErrorState(
    navigateToLoginScreen: () -> Unit, message: String, errorType: AccountErrorType? = null
) {
    var title: String?
    var confirmButtonText: String?
    when (errorType) {
        AccountErrorType.TOKEN_EXPIRED -> {
            title = stringResource(R.string.account_expired_session_title)
            confirmButtonText = stringResource(R.string.account_expired_session_confirm_button)
        }

        AccountErrorType.USER_NOT_FOUND -> {
            title = stringResource(R.string.account_user_not_found_title)
            confirmButtonText = stringResource(R.string.account_user_not_found_confirm_button)
        }

        null -> {
            title = stringResource(R.string.account_user_error_title)
            confirmButtonText = stringResource(R.string.account_user_error_confirm_button)
        }
    }
    RegularDialog(
        confirmButtonAction = navigateToLoginScreen,
        title = title,
        message = message,
        confirmButtonText = confirmButtonText,
    )
}