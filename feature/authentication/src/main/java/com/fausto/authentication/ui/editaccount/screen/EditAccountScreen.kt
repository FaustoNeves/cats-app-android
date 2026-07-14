package com.fausto.authentication.ui.editaccount.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.editaccount.viewmodel.viewstate.EditAccountUIState
import com.fausto.common.constants.CURRENT_PASSWORD_FIELD
import com.fausto.common.constants.NEW_EMAIL_FIELD
import com.fausto.common.constants.NEW_PASSWORD
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularOutlinedTextField

@Composable
fun EditAccountScreen(
    modifier: Modifier = Modifier,
    uiState: EditAccountUIState,
    onBackButtonAction: () -> Unit,
    updateCredentials: () -> Unit,
    updateCurrentEmailInput: (String) -> Unit,
    updateCurrentPasswordInput: (String) -> Unit,
    changeCurrentPasswordVisibility: () -> Unit,
    updateNewPasswordInput: (String) -> Unit,
    changeNewPasswordVisibility: () -> Unit,
) {
    LoadingOverlay(
        isContentDisabled = uiState.isLoading
    ) {
        Column(modifier = modifier.padding(8.dp)) {
            IconBackButton(backButtonAction = onBackButtonAction)
            Text("EditAccountScreen")
            Spacer(modifier.height(24.dp))
            if (uiState.isLoading) LoadingState()
            if (uiState.errorMessage.isNotBlank()) ErrorState(uiState.errorMessage)
            if (uiState.isSuccess == true) SuccessState()
            SetForms(
                updateCredentials = updateCredentials,
                updateCurrentEmailInput = updateCurrentEmailInput,
                currentEmail = uiState.currentEmail,
                userEmailInput = uiState.inputNewEmail,
                emailFormErrorMessage = uiState.formState.getErrorMessage(NEW_EMAIL_FIELD),
                updateCurrentPasswordInput = updateCurrentPasswordInput,
                userCurrentPasswordInput = uiState.inputCurrentPassword,
                currentPasswordFormErrorMessage = uiState.formState.getErrorMessage(
                    CURRENT_PASSWORD_FIELD
                ),
                isCurrentPasswordVisible = uiState.isCurrentPasswordVisible,
                changeCurrentPasswordVisibility = changeCurrentPasswordVisibility,
                updateNewPasswordInput = updateNewPasswordInput,
                userNewPasswordInput = uiState.inputNewPassword,
                userNewPasswordFormErrorMessage = uiState.formState.getErrorMessage(NEW_PASSWORD),
                isNewPasswordVisible = uiState.isNewPasswordVisible,
                changeNewPasswordVisibility = changeNewPasswordVisibility,
            )
        }
    }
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
private fun SuccessState() {
}

@Composable
private fun SetForms(
    updateCredentials: () -> Unit,
    updateCurrentEmailInput: (String) -> Unit,
    currentEmail: String,
    userEmailInput: String,
    emailFormErrorMessage: String?,
    updateCurrentPasswordInput: (String) -> Unit,
    userCurrentPasswordInput: String,
    currentPasswordFormErrorMessage: String?,
    isCurrentPasswordVisible: Boolean,
    changeCurrentPasswordVisibility: () -> Unit,
    updateNewPasswordInput: (String) -> Unit,
    userNewPasswordInput: String,
    userNewPasswordFormErrorMessage: String?,
    isNewPasswordVisible: Boolean,
    changeNewPasswordVisibility: () -> Unit,
) {
    Text(currentEmail)
    RegularOutlinedTextField(
        onValueChange = { updateCurrentEmailInput(it) },
        userInput = userEmailInput,
        supportingText = emailFormErrorMessage
    )
    Spacer(Modifier.height(24.dp))
    Text("Current password")
    PasswordOutlinedTextField(
        userInput = userCurrentPasswordInput,
        onValueChange = { updateCurrentPasswordInput(it) },
        supportingText = currentPasswordFormErrorMessage,
        passwordVisible = isCurrentPasswordVisible,
    ) { changeCurrentPasswordVisibility() }
    Spacer(Modifier.height(12.dp))
    Text("New password")
    PasswordOutlinedTextField(
        onValueChange = { updateNewPasswordInput(it) },
        userInput = userNewPasswordInput,
        supportingText = userNewPasswordFormErrorMessage,
        passwordVisible = isNewPasswordVisible
    ) { changeNewPasswordVisibility() }
    Spacer(Modifier.height(24.dp))
    Button(onClick = {
        updateCredentials()
    }, content = { Text("Update, lets go!!") })
}