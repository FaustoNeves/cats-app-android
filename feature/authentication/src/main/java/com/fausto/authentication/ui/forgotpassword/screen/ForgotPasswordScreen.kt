package com.fausto.authentication.ui.forgotpassword.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.forgotpassword.viewmodel.viewstate.ForgotPasswordUIState
import com.fausto.common.state.FormState
import com.fausto.common.state.TimerState
import com.fausto.designsystem.components.CooldownButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.network.cats.constants.EMAIL_FIELD
import com.fausto.texts.R

@Composable
fun ForgotPasswordScreen(
    modifier: Modifier = Modifier,
    uiState: ForgotPasswordUIState,
    updateEmailInput: (String) -> Unit,
    onSendPasswordResetEmail: () -> Unit,
    onBackButtonAction: () -> Unit,
) {
    LoadingOverlay(isContentDisabled = uiState.isLoading, content = {
        Column(modifier = modifier.padding(8.dp)) {
            IconButton(
                onClick = {
                    onBackButtonAction()
                },
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Default.ArrowBack,
                    contentDescription = stringResource(R.string.back_button_content_description)
                )
            }
            if (uiState.successMessageId == null) SetForms(
                emailInput = uiState.emailInput,
                updateEmailInput = updateEmailInput,
                onSendPasswordResetEmail = onSendPasswordResetEmail,
                formState = uiState.formState
            )
            if (uiState.isLoading) LoadingState()
            uiState.successMessageId?.let {
                SuccessState(
                    stringResource(it),
                    isRequestButtonEnabled = uiState.isSendPasswordResetEmailEnabled,
                    onSendPasswordResetEmail = onSendPasswordResetEmail,
                    timerState = uiState.timerState,
                )
            }
            uiState.errorMessageId?.let {
                ErrorState(stringResource(it))
            }
        }
    })
}

@Composable
private fun SetForms(
    emailInput: String,
    updateEmailInput: (String) -> Unit,
    onSendPasswordResetEmail: () -> Unit,
    formState: FormState
) {
    Text(stringResource(R.string.forgot_password_inform_registered_email))
    Spacer(modifier = Modifier.height(8.dp))
    RegularOutlinedTextField(
        userInput = emailInput,
        onValueChange = updateEmailInput,
        label = { Text(stringResource(R.string.forgot_password_email_field)) },
        supportingText = formState.getErrorMessage(EMAIL_FIELD),
        isEmailField = true,
    )
    Spacer(modifier = Modifier.height(8.dp))
    Button(onClick = { onSendPasswordResetEmail() }, content = {
        Text(stringResource(R.string.forgot_password_confirm))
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
private fun SuccessState(
    successMessage: String,
    isRequestButtonEnabled: Boolean,
    onSendPasswordResetEmail: () -> Unit,
    timerState: TimerState
) {
    Text(successMessage)
    Text(stringResource(R.string.forgot_password_didnt_receive_email))
    if (isRequestButtonEnabled) Text(stringResource(R.string.forgot_password_request_verification))
    else Text(
        stringResource(
            R.string.forgot_password_try_again_countdown, timerState.currentCountdown.toString()
        )
    )
    Spacer(modifier = Modifier.height(8.dp))
    CooldownButton(enabled = isRequestButtonEnabled, onClick = {
        onSendPasswordResetEmail()
    }, content = {
        Text(stringResource(R.string.forgot_password_request_again))
    })
}

