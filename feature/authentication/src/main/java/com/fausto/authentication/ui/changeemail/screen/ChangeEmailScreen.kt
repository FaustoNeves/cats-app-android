package com.fausto.authentication.ui.changeemail.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.changeemail.viewmodel.viewstate.AccountErrorType
import com.fausto.authentication.ui.changeemail.viewmodel.viewstate.ChangeEmailUIState
import com.fausto.common.state.FormState
import com.fausto.common.state.TimerState
import com.fausto.designsystem.components.CooldownButton
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularDialog
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.network.cats.constants.CURRENT_PASSWORD_FIELD
import com.fausto.network.cats.constants.NEW_EMAIL_FIELD
import com.fausto.texts.R

@Composable
fun ChangeEmailScreen(
    modifier: Modifier = Modifier,
    uiState: ChangeEmailUIState,
    updateEmailInput: (String) -> Unit,
    updatePasswordInput: (String) -> Unit,
    onChangeEmail: () -> Unit,
    togglePasswordVisibility: () -> Unit,
    onClearSession: () -> Unit,
    onBackButtonAction: () -> Unit
) {
    LoadingOverlay(
        isContentDisabled = uiState.isLoading
    ) {
        Column(modifier = modifier.padding(8.dp)) {
            IconBackButton { onBackButtonAction() }
            Card {
                Column(modifier = modifier.padding(8.dp)) {
                    Text(
                        text = stringResource(R.string.change_email_current_address),
                        color = MaterialTheme.colorScheme.secondary,
                        style = MaterialTheme.typography.labelSmall
                    )
                    Text(uiState.currentEmail)
                }
            }
            Spacer(Modifier.height(24.dp))
            if (uiState.successMessageId == null) SetForms(
                formState = uiState.formState,
                emailInput = uiState.emailInput,
                updateEmailInput = updateEmailInput,
                passwordInput = uiState.passwordInput,
                updatePasswordInput = updatePasswordInput,
                isPasswordVisible = uiState.isPasswordVisible,
                togglePasswordVisibility = togglePasswordVisibility,
                onChangeEmail = onChangeEmail,
            )
            Spacer(Modifier.height(18.dp))
            if (uiState.errorType != null) uiState.errorMessageId?.let {
                ErrorState(
                    errorType = uiState.errorType,
                    errorMessage = stringResource(it),
                    onClearSession = onClearSession
                )
            }
            if (uiState.successMessageId != null) SuccessState(
                successMessage = stringResource(uiState.successMessageId),
                timerState = uiState.timerState,
                requestAgainAvailable = uiState.requestAgainAvailable,
                onChangeEmail = onChangeEmail,
            )
            if (uiState.isLoading) LoadingState()
        }
    }
}

@Composable
private fun LoadingState() {
    IndeterminateCircularIndicator()
}

@Composable
private fun ErrorState(
    errorType: AccountErrorType?,
    errorMessage: String,
    onClearSession: () -> Unit,
) {
    when (errorType) {
        AccountErrorType.TOKEN_EXPIRED, AccountErrorType.USER_NOT_FOUND -> {
            RegularDialog(
                confirmButtonAction = onClearSession,
                title = if (errorType == AccountErrorType.TOKEN_EXPIRED) stringResource(R.string.change_email_expired_session_title) else stringResource(
                    R.string.change_email_user_not_found_title
                ),
                message = errorMessage,
                confirmButtonText = stringResource(R.string.change_email_expired_session_confirm_button),
            )
        }

        else -> {
            Text(errorMessage)
        }
    }
}

@Composable
private fun SuccessState(
    successMessage: String,
    timerState: TimerState,
    requestAgainAvailable: Boolean,
    onChangeEmail: () -> Unit,
) {
    Text(successMessage)
    Spacer(Modifier.height(18.dp))
    if (requestAgainAvailable) Text(stringResource(R.string.change_email_request_again_available))
    else Text(
        stringResource(
            R.string.change_email_request_countdown, timerState.currentCountdown.toString()
        )
    )
    CooldownButton(
        enabled = requestAgainAvailable, onClick = onChangeEmail
    ) { Text(stringResource(R.string.change_email_request_again)) }
}

@Composable
private fun SetForms(
    formState: FormState,
    emailInput: String,
    updateEmailInput: (String) -> Unit,
    passwordInput: String,
    updatePasswordInput: (String) -> Unit,
    isPasswordVisible: Boolean,
    togglePasswordVisibility: () -> Unit,
    onChangeEmail: () -> Unit
) {
    Text(stringResource(R.string.change_email_title))
    RegularOutlinedTextField(
        userInput = emailInput,
        onValueChange = updateEmailInput,
        label = { Text(stringResource(R.string.change_email_email_label)) },
        supportingText = formState.getErrorMessage(NEW_EMAIL_FIELD),
        isEmailField = true
    )
    Spacer(Modifier.height(18.dp))
    Text(stringResource(R.string.change_email_password))
    PasswordOutlinedTextField(
        userInput = passwordInput,
        onValueChange = updatePasswordInput,
        supportingText = formState.getErrorMessage(CURRENT_PASSWORD_FIELD),
        passwordVisible = isPasswordVisible,
        onPasswordVisibilityChange = togglePasswordVisibility,
        label = { Text(stringResource(R.string.change_email_password_label)) })
    Spacer(Modifier.height(24.dp))
    Button(
        onClick = { onChangeEmail() }) { Text(stringResource(R.string.change_email_confirm)) }
}