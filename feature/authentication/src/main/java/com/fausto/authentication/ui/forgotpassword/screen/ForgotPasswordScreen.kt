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
import com.fausto.designsystem.components.CooldownButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.texts.R

@Composable
fun ForgotPasswordScreen(
    modifier: Modifier = Modifier,
    uiState: ForgotPasswordUIState,
    onUpdateEmailUserInput: (String) -> Unit,
    onSendPasswordResetEmail: () -> Unit,
    onBackButtonAction: () -> Unit,
) {
    LoadingOverlay(isContentEnabled = uiState.isLoading, content = {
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
            if (uiState.successMessage.isNullOrEmpty()) SetForms(
                email = uiState.emailUserInput,
                onUpdateEmail = onUpdateEmailUserInput,
                onSendPasswordResetEmail = onSendPasswordResetEmail
            )
            if (uiState.isLoading) LoadingState()
            uiState.successMessage?.let {
                SuccessState(
                    it,
                    isRequestButtonEnabled = uiState.isSendPasswordResetEmailEnabled,
                    onSendPasswordResetEmail = onSendPasswordResetEmail,
                    currentCooldown = uiState.currentCooldown,
                )
            }
            uiState.errorMessage?.let {
                ErrorState(it)
            }
        }
    })
}

@Composable
private fun SetForms(email: String, onUpdateEmail: (String) -> Unit, onSendPasswordResetEmail: () -> Unit) {
    Text("Inform your registered email to reset your password")
    Spacer(modifier = Modifier.height(8.dp))
    RegularOutlinedTextField(
        userInput = email,
        onValueChange = onUpdateEmail,
        isEmailField = true,
        label = { Text("Email") })
    Spacer(modifier = Modifier.height(8.dp))
    Button(onClick = { onSendPasswordResetEmail() }, content = {
        Text("Confirm")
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
    currentCooldown: Int
) {
    Text(successMessage)
    Text("Didn't receive an email?")
    if (isRequestButtonEnabled) Text("You may request another verification")
    else Text("You may try again in $currentCooldown seconds")
    Spacer(modifier = Modifier.height(8.dp))
    CooldownButton(enabled = isRequestButtonEnabled, onClick = {
        onSendPasswordResetEmail()
    }, content = {
        Text("Request again")
    })
}

