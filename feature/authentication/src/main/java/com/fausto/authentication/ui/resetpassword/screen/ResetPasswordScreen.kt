package com.fausto.authentication.ui.resetpassword.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.resetpassword.viewmodel.viewstate.ResetPasswordUIState
import com.fausto.common.state.FormState
import com.fausto.common.state.TimerState
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.network.cats.constants.CONFIRM_PASSWORD_FIELD
import com.fausto.network.cats.constants.PASSWORD_FIELD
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
            if (uiState.successMessageId == null) {
                IconBackButton(
                    backButtonAction = { onBackButtonAction() })
                Text(stringResource(R.string.password_reset_title))
                Spacer(modifier = Modifier.height(16.dp))
                SetForms(
                    uiState = uiState, formState = uiState.formState,
                    updatePasswordInput = updatePasswordInput,
                    updateConfirmPasswordInput = updateConfirmPasswordInput,
                    togglePasswordVisibility = togglePasswordVisibility,
                    toggleConfirmPasswordVisibility = toggleConfirmPasswordVisibility,
                    onConfirmResetPassword = onConfirmResetPassword,
                )
            }
            if (uiState.isLoading) LoadingState()
            if (uiState.errorMessageId != null) ErrorState(stringResource(uiState.errorMessageId))
            if (uiState.successMessageId != null) SuccessState(
                stringResource(uiState.successMessageId), uiState.timerState
            )
        }
    })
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
private fun SuccessState(successMessage: String, timerState: TimerState) {
    Text(successMessage)
    Text(stringResource(R.string.redirect_to_account, timerState.currentCountdown.toString()))
}

@Composable
private fun SetForms(
    formState: FormState,
    uiState: ResetPasswordUIState,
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
        supportingText = formState.getErrorMessage(PASSWORD_FIELD),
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
        supportingText = formState.getErrorMessage(CONFIRM_PASSWORD_FIELD),
    )
    Button(
        onClick = { onConfirmResetPassword() },
        content = { Text(stringResource(R.string.password_reset_confirm)) })
}