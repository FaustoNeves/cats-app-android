package com.fausto.authentication.ui.register.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterUIState
import com.fausto.common.constants.CONFIRM_PASSWORD_FIELD
import com.fausto.common.constants.EMAIL_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.state.FormState
import com.fausto.designsystem.components.CooldownButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.texts.R.string.back_button_content_description
import com.fausto.texts.R.string.confirm_password_text_field_label
import com.fausto.texts.R.string.didnot_receive_an_email
import com.fausto.texts.R.string.email_text_field_label
import com.fausto.texts.R.string.password_text_field_label
import com.fausto.texts.R.string.register_confirm_button
import com.fausto.texts.R.string.register_screen_title
import com.fausto.texts.R.string.request_another_email
import com.fausto.texts.R.string.request_another_email_available
import com.fausto.texts.R.string.request_confirm

@Composable
internal fun RegisterScreen(
    modifier: Modifier = Modifier,
    uiState: RegisterUIState,
    onConfirmRegister: () -> Unit,
    updateEmailInput: (String) -> Unit,
    updatePasswordInput: (String) -> Unit,
    updateConfirmPasswordInput: (String) -> Unit,
    togglePasswordVisibility: () -> Unit,
    toggleConfirmPasswordVisibility: () -> Unit,
    onResendVerification: () -> Unit,
    onBackButtonAction: () -> Unit,
) {
    LoadingOverlay(isContentDisabled = uiState.isLoading, content = {
        Column(
            modifier = modifier.padding(8.dp)
        ) {
            IconButton(onClick = {
                onBackButtonAction()
            }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Default.ArrowBack,
                    contentDescription = stringResource(back_button_content_description)
                )
            }
            Text(stringResource(register_screen_title))
            Spacer(modifier = Modifier.height(18.dp))
            if (!uiState.isRegisteredSuccess) {
                SetForms(
                    uiState.formState,
                    onConfirmRegister,
                    uiState.emailInput,
                    updateEmailInput,
                    uiState.passwordInput,
                    updatePasswordInput,
                    uiState.confirmPasswordInput,
                    updateConfirmPasswordInput,
                    uiState.isPasswordVisible,
                    uiState.isConfirmPasswordVisible,
                    togglePasswordVisibility,
                    toggleConfirmPasswordVisibility,
                    uiState.isLoading
                )
            }
            if (uiState.errorMessage != null) ErrorState(uiState.errorMessage)
            if (uiState.successMessage != null) {
                SuccessState(
                    uiState.resendVerificationUIState.isResendingAvailable,
                    uiState.successMessage,
                    uiState.resendVerificationUIState.resendVerificationCooldown,
                    onResendVerification
                )
            }
            if (uiState.isLoading) LoadingState()
        }
    })
}

@Composable
private fun SetForms(
    formState: FormState,
    onConfirmRegister: () -> Unit,
    emailInput: String,
    updateEmailInput: (String) -> Unit,
    passwordInput: String,
    updatePasswordInput: (String) -> Unit,
    confirmPasswordInput: String,
    updateConfirmPasswordInput: (String) -> Unit,
    passwordVisible: Boolean,
    confirmPasswordVisible: Boolean,
    togglePasswordVisibility: () -> Unit,
    toggleConfirmPasswordVisibility: () -> Unit,
    isLoading: Boolean,
) {
    Column {
        Text(stringResource(email_text_field_label))
        RegularOutlinedTextField(
            userInput = emailInput,
            onValueChange = { updateEmailInput(it) },
            enabled = !isLoading,
            supportingText = formState.getErrorMessage(EMAIL_FIELD),
            isEmailField = true,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(stringResource(password_text_field_label))
        PasswordOutlinedTextField(
            userInput = passwordInput,
            onValueChange = { updatePasswordInput(it) },
            enabled = !isLoading,
            passwordVisible = passwordVisible,
            onPasswordVisibilityChange = {
                togglePasswordVisibility()
            },
            errorMessage = formState.getErrorMessage(PASSWORD_FIELD)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(stringResource(confirm_password_text_field_label))
        PasswordOutlinedTextField(
            userInput = confirmPasswordInput,
            onValueChange = { updateConfirmPasswordInput(it) },
            enabled = !isLoading,
            passwordVisible = confirmPasswordVisible,
            onPasswordVisibilityChange = {
                toggleConfirmPasswordVisibility()
            },
            errorMessage = formState.getErrorMessage(CONFIRM_PASSWORD_FIELD)
        )
        Spacer(modifier = Modifier.height(18.dp))
        Button(onClick = {
            onConfirmRegister()
        }, content = {
            Text(stringResource(register_confirm_button))
        }, enabled = !isLoading)
    }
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
private fun SuccessState(
    isResendingAvailable: Boolean,
    successMessage: String,
    resendVerificationCooldown: Int,
    onResendVerification: () -> Unit
) {
    Column {
        Text(
            successMessage
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(stringResource(didnot_receive_an_email))
        if (isResendingAvailable) {
            stringResource(request_another_email_available)
        } else {
            Text(stringResource(request_another_email, resendVerificationCooldown))
        }
        CooldownButton(enabled = isResendingAvailable, onClick = {
            onResendVerification()
        }, content = {
            Text(stringResource(request_confirm))
        })
    }
}