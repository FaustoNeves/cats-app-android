package com.fausto.authentication.ui.account.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIState
import com.fausto.common.constants.CURRENT_PASSWORD_FIELD
import com.fausto.common.constants.NAME_FIELD
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.ProfileAvatar
import com.fausto.designsystem.components.SectionItem
import com.fausto.designsystem.components.TextFieldDialog
import com.fausto.texts.R

@Composable
internal fun AccountScreen(
    modifier: Modifier = Modifier,
    uiState: AccountUIState,
    onLogout: () -> Unit,
    onEditAccount: (String) -> Unit,
    onDeleteAccount: () -> Unit,
    onBackButtonAction: () -> Unit,
    updateNameInput: (String) -> Unit,
    updateConfirmPasswordInput: (String) -> Unit,
    togglePasswordVisibility: () -> Unit,
    onUpdateUserProfile: () -> Unit,
) {
    LoadingOverlay(
        isContentDisabled = uiState.isLoading
    ) {
        Column(modifier = modifier.padding(8.dp)) {
            IconBackButton(backButtonAction = onBackButtonAction)
            val showAlertDialogForNamingSetState = rememberSaveable { mutableStateOf(false) }
            val showDialogForDeleteAccountState = rememberSaveable { mutableStateOf(false) }
            if (uiState.isSuccess == true) uiState.userEmail?.let {
                SuccessState(
                    showAlertDialogForNamingSetState = showAlertDialogForNamingSetState,
                    showDialogForDeleteAccountState = showDialogForDeleteAccountState,
                    onLogout = onLogout,
                    onEditAccount = onEditAccount,
                    userEmail = it,
                    userName = uiState.userName,
                )
            }
            if (uiState.errorMessage != null) {
                uiState.errorMessage?.let { errorMessage ->
                    ErrorState(errorMessage)
                }
            }
            if (showAlertDialogForNamingSetState.value) {
                ShowAlertDialogForNamingSet(
                    inputUserName = uiState.inputUserName,
                    updateNameInput = updateNameInput,
                    onUpdateUserProfile = onUpdateUserProfile,
                    setShowDialogState = { showAlertDialogForNamingSetState.value = false },
                    errorMessage = uiState.formState.getErrorMessage(field = NAME_FIELD),
                )
            }
            if (showDialogForDeleteAccountState.value) {
                ShowDialogForDeleteAccount(
                    inputConfirmPassword = uiState.inputConfirmPassword,
                    updateConfirmPasswordInput = updateConfirmPasswordInput,
                    isPasswordVisible = uiState.isPasswordVisible,
                    togglePasswordVisibility = togglePasswordVisibility,
                    onDeleteAccount = onDeleteAccount,
                    setShowDialogState = { showDialogForDeleteAccountState.value = false },
                    supportingText = uiState.formState.getErrorMessage(field = CURRENT_PASSWORD_FIELD),
                    errorMessage = uiState.errorMessageInDialog,
                    isContentDisabled = uiState.isDialogDisabled
                )
            }
            if (uiState.isLoading) LoadingState()
        }
    }
}

@Composable
private fun SuccessState(
    showAlertDialogForNamingSetState: MutableState<Boolean>,
    showDialogForDeleteAccountState: MutableState<Boolean>,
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
            onEditClick = { showAlertDialogForNamingSetState.value = true })
    } else {
        Text(modifier = Modifier.clickable {
            showAlertDialogForNamingSetState.value = true
        }, text = stringResource(R.string.account_provide_name))
    }
    Spacer(modifier = Modifier.height(24.dp))
    SectionItems(userEmail, onLogout, onEditAccount, showDialogForDeleteAccountState)
}

@Composable
private fun LoadingState() {
    IndeterminateCircularIndicator(modifier = Modifier.fillMaxSize())
}

@Composable
private fun ErrorState(errorMessage: String) {
    Text(errorMessage)
}

@Composable
private fun SectionItems(
    userEmail: String,
    onLogout: () -> Unit,
    onEditAccount: (String) -> Unit,
    showDialogForDeleteAccount: MutableState<Boolean>,
) {
    SectionItem(
        icon = Icons.Outlined.Edit,
        contentDescription = stringResource(R.string.account_edit_icon_content_description),
        description = stringResource(R.string.account_edit_description),
        onAction = { onEditAccount(userEmail) })
    Spacer(modifier = Modifier.height(24.dp))
    SectionItem(
        icon = Icons.AutoMirrored.Outlined.Logout,
        contentDescription = stringResource(R.string.account_logout_icon_content_description),
        description = stringResource(R.string.account_logout_description),
        onAction = onLogout
    )
    Spacer(modifier = Modifier.height(24.dp))
    SectionItem(
        icon = Icons.Outlined.Delete,
        contentDescription = stringResource(R.string.account_logout_icon_content_description),
        contentColor = Color.Red,
        description = stringResource(R.string.account_delete),
        onAction = { showDialogForDeleteAccount.value = true })
}

@Composable
private fun ShowAlertDialogForNamingSet(
    inputUserName: String,
    updateNameInput: (String) -> Unit,
    onUpdateUserProfile: () -> Unit,
    setShowDialogState: () -> Unit,
    errorMessage: String?,
) {
    TextFieldDialog(
        onDismissRequest = setShowDialogState,
        userInput = inputUserName,
        updateUserInput = { updateNameInput(it) },
        message = stringResource(R.string.account_insert_name),
        confirmButtonAction = onUpdateUserProfile,
        dismissButtonAction = setShowDialogState,
        supportingText = errorMessage,
    )
}

@Composable
private fun ShowDialogForDeleteAccount(
    inputConfirmPassword: String,
    updateConfirmPasswordInput: (String) -> Unit,
    isPasswordVisible: Boolean,
    togglePasswordVisibility: () -> Unit,
    onDeleteAccount: () -> Unit,
    setShowDialogState: () -> Unit,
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