package com.fausto.authentication.ui.login.screen

import androidx.compose.foundation.clickable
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
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginUIState
import com.fausto.common.constants.EMAIL_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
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
                uiState.formState,
                uiState.emailInput,
                updateEmailInput,
                uiState.passwordInput,
                uiState.isPasswordVisible,
                updatePasswordInput,
                togglePasswordVisibility,
                onLogin,
                onRegister,
                onForgotPassword
            )
            if (uiState.errorMessage != null) ErrorState(uiState.errorMessage)
            if (uiState.isLoading) LoadingState()
        }
    })
}

@Composable
private fun SetForms(
    formState: FormState,
    emailInput: String,
    updateEmailInput: (String) -> Unit,
    passwordInput: String,
    isPasswordVisible: Boolean,
    updatePasswordInput: (String) -> Unit,
    togglePasswordVisibility: () -> Unit,
    onLogin: () -> Unit,
    onRegister: () -> Unit,
    onForgotPassword: () -> Unit
) {
    Text(stringResource(email_text_field_label))
    RegularOutlinedTextField(
        modifier = Modifier,
        userInput = emailInput,
        onValueChange = { updateEmailInput(it) },
        supportingText = formState.getErrorMessage(EMAIL_FIELD),
        isEmailField = true,
    )
    Spacer(modifier = Modifier.height(8.dp))
    Text(stringResource(password_text_field_label))
    PasswordOutlinedTextField(
        modifier = Modifier,
        userInput = passwordInput,
        onValueChange = { updatePasswordInput(it) },
        passwordVisible = isPasswordVisible,
        onPasswordVisibilityChange = {
            togglePasswordVisibility()
        },
        errorMessage = formState.getErrorMessage(PASSWORD_FIELD),
    )
    Spacer(modifier = Modifier.height(16.dp))
    Button(onClick = { onLogin() }, content = {
        Text(stringResource(R.string.login_button))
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
}

@Composable
private fun LoadingState() {
    IndeterminateCircularIndicator(modifier = Modifier.fillMaxSize())
}

@Composable
private fun ErrorState(errorMessage: String) {
    Text(errorMessage)
}