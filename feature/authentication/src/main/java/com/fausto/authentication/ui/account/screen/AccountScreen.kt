package com.fausto.authentication.ui.account.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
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
    onBackButtonAction: () -> Unit,
    updateUserInput: (String) -> Unit,
    onUpdateUserProfile: () -> Unit,
) {
    LoadingOverlay(
        isContentEnabled = uiState.isLoading
    ) {
        Column(modifier = modifier.padding(8.dp)) {
            IconBackButton(backButtonAction = onBackButtonAction)
            val showDialog = rememberSaveable { mutableStateOf(false) }
            if (uiState.isSuccess == true) uiState.userEmail?.let {
                SuccessState(
                    showDialog = showDialog,
                    onLogout = onLogout,
                    onEditAccount = onEditAccount,
                    userEmail = it,
                    userName = uiState.userName,
                )
            }
            else if (uiState.errorMessage != null) {
                uiState.errorMessage?.let { errorMessage ->
                    ErrorState(errorMessage)
                }
            }
            if (showDialog.value) {
                ShowAlertDialogForNamingSet(
                    inputUserName = uiState.inputUserName,
                    updateUserInput = updateUserInput,
                    errorMessage = uiState.formState.getErrorMessage(field = NAME_FIELD),
                    setShowDialogState = { showDialog.value = false },
                    onUpdateUserProfile = onUpdateUserProfile,
                )
            }
            if (uiState.isLoading) LoadingState()
        }
    }
}

@Composable
private fun SuccessState(
    showDialog: MutableState<Boolean>,
    onLogout: () -> Unit,
    onEditAccount: (String) -> Unit,
    userEmail: String,
    userName: String?,
) {
    Spacer(modifier = Modifier.height(18.dp))
    if (userName != null) {
        ProfileAvatar(
            name = userName, imageUrl = null, onEditClick = { showDialog.value = true })
    } else {
        Text(modifier = Modifier.clickable {
            showDialog.value = true
        }, text = stringResource(R.string.account_provide_name))
    }
    Spacer(modifier = Modifier.height(24.dp))
    SectionItems(userEmail, onLogout, onEditAccount)
}

@Composable
private fun LoadingState() {
    IndeterminateCircularIndicator()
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
        description = stringResource(R.string.account_delete)
    )
}

@Composable
private fun ShowAlertDialogForNamingSet(
    inputUserName: String,
    updateUserInput: (String) -> Unit,
    errorMessage: String?,
    setShowDialogState: () -> Unit,
    onUpdateUserProfile: () -> Unit,
) {
    TextFieldDialog(
        onDismissRequest = setShowDialogState,
        userInput = inputUserName,
        updateUserInput = { updateUserInput(it) },
        message = stringResource(R.string.account_insert_name),
        confirmButtonAction = onUpdateUserProfile,
        dismissButtonAction = setShowDialogState,
        errorMessage = errorMessage,
    )
}