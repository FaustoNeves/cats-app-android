package com.fausto.authentication.ui.login.screen

import androidx.compose.foundation.clickable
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
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginUIState
import com.fausto.network.cats.constants.EMAIL_FIELD
import com.fausto.network.cats.constants.PASSWORD_FIELD
import com.fausto.common.state.FormState
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.texts.R
import com.fausto.texts.R.string.email_text_field_label
import com.fausto.texts.R.string.password_text_field_label

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    uiState: LoginUIState,
    onLogin: () -> Unit,
    onLoginOAuth: () -> Unit,
    onRegister: () -> Unit,
    onForgotPassword: () -> Unit,
    updateEmailInput: (String) -> Unit,
    updatePasswordInput: (String) -> Unit,
    togglePasswordVisibility: () -> Unit,
    onBackButtonAction: () -> Unit,
) {
    LoadingOverlay(isContentDisabled = uiState.isLoading, content = {
        Column(
            modifier = modifier.padding(8.dp)
        ) {
            IconBackButton(
                backButtonAction = { onBackButtonAction() })
            Text(stringResource(R.string.login_title))
            Spacer(modifier = Modifier.height(18.dp))
            SetForms(
                Modifier.padding(bottom = 16.dp),
                uiState.formState,
                uiState.emailInput,
                updateEmailInput,
                uiState.passwordInput,
                uiState.isPasswordVisible,
                updatePasswordInput,
                togglePasswordVisibility,
            )
            Button(onClick = { onLogin() }, content = {
                Text(stringResource(R.string.login_button))
            })
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                onLoginOAuth()
            }, content = {
                Text(stringResource(R.string.login_button_oauth))
            })
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                modifier = Modifier.clickable { onRegister() },
                text = stringResource(R.string.create_account_notification)
            )
            Text(
                modifier = Modifier.clickable { onForgotPassword() },
                text = stringResource(R.string.forgot_password)
            )
            if (uiState.errorMessageId != null) ErrorState(stringResource(uiState.errorMessageId))
            if (uiState.isLoading) LoadingState()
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
private fun SetForms(
    modifier: Modifier = Modifier,
    formState: FormState,
    emailInput: String,
    updateEmailInput: (String) -> Unit,
    passwordInput: String,
    isPasswordVisible: Boolean,
    updatePasswordInput: (String) -> Unit,
    togglePasswordVisibility: () -> Unit,
) {
    Column(modifier = modifier) {
        Text(stringResource(email_text_field_label))
        RegularOutlinedTextField(
            userInput = emailInput,
            onValueChange = updateEmailInput,
            supportingText = formState.getErrorMessage(EMAIL_FIELD),
            isEmailField = true,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(stringResource(password_text_field_label))
        PasswordOutlinedTextField(
            userInput = passwordInput,
            onValueChange = updatePasswordInput,
            passwordVisible = isPasswordVisible,
            onPasswordVisibilityChange = {
                togglePasswordVisibility()
            },
            supportingText = formState.getErrorMessage(PASSWORD_FIELD),
        )
    }
}