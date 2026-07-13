package com.fausto.authentication.ui.resetpassword.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.resetpassword.viewmodel.viewstate.ResetPasswordUIState
import com.fausto.common.constants.CONFIRM_PASSWORD_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.state.FormState
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.texts.R

@Composable
fun ResetPasswordScreen(
    modifier: Modifier = Modifier,
    uiState: ResetPasswordUIState,
    updatePasswordInput: (String) -> Unit,
    updateConfirmPasswordInput: (String) -> Unit,
    togglePasswordVisibility: () -> Unit,
    toggleConfirmPasswordVisibility: () -> Unit,
    onConfirmResetPassword: () -> Unit,
    onBackButtonAction: () -> Unit,
) {
    LoadingOverlay(isContentDisabled = uiState.isLoading, content = {
        Column(modifier = modifier.padding(8.dp)) {
            IconBackButton(
                backButtonAction = { onBackButtonAction() })
            Text(stringResource(R.string.password_reset_title))
            Spacer(modifier = Modifier.height(16.dp))
            if (uiState.successMessage == null) SetForms(
                uiState = uiState, formState = uiState.formState,
                updatePasswordInput = updatePasswordInput,
                updateConfirmPasswordInput = updateConfirmPasswordInput,
                togglePasswordVisibility = togglePasswordVisibility,
                toggleConfirmPasswordVisibility = toggleConfirmPasswordVisibility,
                onConfirmResetPassword = onConfirmResetPassword,
            )
            if (uiState.isLoading) LoadingState()
            if (uiState.errorMessage != null) ErrorState(uiState.errorMessage)
            if (uiState.successMessage != null) SuccessState(
                uiState.successMessage, uiState.countdownStartsAt
            )
        }
    })
}

@Composable
private fun SetForms(
    uiState: ResetPasswordUIState,
    formState: FormState,
    updatePasswordInput: (String) -> Unit,
    updateConfirmPasswordInput: (String) -> Unit,
    togglePasswordVisibility: () -> Unit,
    toggleConfirmPasswordVisibility: () -> Unit,
    onConfirmResetPassword: () -> Unit,
) {
    PasswordOutlinedTextField(
        modifier = Modifier,
        userInput = uiState.passwordInput,
        onValueChange = updatePasswordInput,
        passwordVisible = uiState.isPasswordVisible,
        onPasswordVisibilityChange = {
            togglePasswordVisibility()
        },
        errorMessage = formState.getErrorMessage(PASSWORD_FIELD),
    )
    Spacer(modifier = Modifier.height(8.dp))
    PasswordOutlinedTextField(
        modifier = Modifier,
        userInput = uiState.confirmPasswordInput,
        onValueChange = updateConfirmPasswordInput,
        passwordVisible = uiState.isConfirmPasswordVisible,
        onPasswordVisibilityChange = {
            toggleConfirmPasswordVisibility()
        },
        errorMessage = formState.getErrorMessage(CONFIRM_PASSWORD_FIELD),
    )
    Button(
        onClick = { onConfirmResetPassword() },
        content = { Text(stringResource(R.string.password_reset_confirm)) })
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
private fun SuccessState(successMessage: String, countdownToRedirectToAccount: Int) {
    Text(successMessage)
    Text(stringResource(R.string.redirect_to_account, countdownToRedirectToAccount))
}