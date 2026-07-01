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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.account.viewmodel.viewstate.AccountUIState
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.SectionItem
import com.fausto.designsystem.components.TextFieldDialog
import com.fausto.texts.R

@Composable
internal fun AccountScreen(
    modifier: Modifier = Modifier,
    uiState: AccountUIState,
    onLogout: () -> Unit,
    loadUserProfile: () -> Unit,
    onEditAccount: (String) -> Unit,
    onBackButtonAction: () -> Unit
) {
    Column(modifier = modifier.padding(8.dp)) {
        IconBackButton(backButtonAction = onBackButtonAction)
        if (uiState.isLoading) LoadingState()
        else if (uiState.isSuccess == true) uiState.userEmail?.let {
            val showDialog = remember { mutableStateOf(false) }
            SuccessState(
                showDialog = showDialog,
                onLogout = onLogout,
                loadUserProfile = loadUserProfile,
                onEditAccount = onEditAccount,
                userEmail = it,
                userName = uiState.userName
            )
        }
        else if (uiState.errorMessage != null) {
            uiState.errorMessage?.let { errorMessage ->
                ErrorState(errorMessage)
            }
        }
    }
}

@Composable
private fun SuccessState(
    showDialog: MutableState<Boolean>,
    onLogout: () -> Unit,
    loadUserProfile: () -> Unit,
    onEditAccount: (String) -> Unit,
    userEmail: String,
    userName: String?
) {
    if (showDialog.value) {
        TextFieldDialog(
            onDismissRequest = { showDialog.value = false },
            userInput = "",
            updateUserInput = {},
            message = "What is your name?"
        )
    }
    Spacer(modifier = Modifier.height(18.dp))
    if (userName != null) {
        Text(userName)
    } else {
        Text(modifier = Modifier.clickable {
            showDialog.value = true
        }, text = stringResource(R.string.account_provide_name))
    }
    Spacer(modifier = Modifier.height(24.dp))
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
private fun LoadingState() {
    IndeterminateCircularIndicator()
}

@Composable
private fun ErrorState(errorMessage: String) {
    Text(errorMessage)
}

@Composable
private fun ShowAlertDialogForNamingSet() {

}