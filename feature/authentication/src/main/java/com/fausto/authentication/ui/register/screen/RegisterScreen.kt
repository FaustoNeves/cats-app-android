package com.fausto.authentication.ui.register.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.fausto.texts.R
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterUIState
import com.fausto.authentication.ui.register.viewmodel.viewstate.ResendVerificationUIState
import com.fausto.common.constants.CONFIRM_PASSWORD_FIELD
import com.fausto.common.constants.EMAIL_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.state.FormState
import com.fausto.designsystem.components.CooldownButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularOutlinedTextField

@Composable
internal fun RegisterScreen(
    modifier: Modifier = Modifier,
    uiState: RegisterUIState,
    formState: FormState,
    onConfirmRegister: () -> Unit,
    emailInput: String,
    passwordInput: String,
    updateEmailInput: (String) -> Unit,
    updatePasswordInput: (String) -> Unit,
    confirmPasswordInput: String,
    updateConfirmPasswordInput: (String) -> Unit,
    passwordVisible: Boolean,
    confirmPasswordVisible: Boolean,
    togglePasswordVisibility: () -> Unit,
    toggleConfirmPasswordVisibility: () -> Unit,
    isLoading: Boolean,
    resendVerificationState: ResendVerificationUIState,
    onResendVerification: () -> Unit,
    backButtonAction: () -> Unit,
) {
    LoadingOverlay(isLoading = isLoading, content = {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            IconButton(onClick = {
                backButtonAction()
            }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Default.ArrowBack,
                    contentDescription = stringResource(R.string.back_button_content_description)
                )
            }
            Text("Register Screen")
            Spacer(modifier = Modifier.height(18.dp))
            if (!uiState.isRegisteredSuccess) {
                SetForms(
                    formState,
                    onConfirmRegister,
                    emailInput,
                    updateEmailInput,
                    passwordInput,
                    updatePasswordInput,
                    confirmPasswordInput,
                    updateConfirmPasswordInput,
                    passwordVisible,
                    confirmPasswordVisible,
                    togglePasswordVisibility,
                    toggleConfirmPasswordVisibility,
                    isLoading
                )
            }
            if (uiState.error != null) Text(uiState.error.errorMessage)
            if (uiState.successMessage != null) {
                SuccessState(uiState.successMessage, resendVerificationState, onResendVerification)
            }
            if (uiState.isLoading) IndeterminateCircularIndicator()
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
        Text(stringResource(R.string.email_text_field_label))
        RegularOutlinedTextField(
            userInput = emailInput,
            onValueChange = { updateEmailInput(it) },
            enabled = !isLoading,
            isError = formState.hasError(EMAIL_FIELD),
            errorMessage = formState.getErrorMessage(EMAIL_FIELD),
            isEmailField = true,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(stringResource(R.string.password_text_field_label))
        PasswordOutlinedTextField(
            userInput = passwordInput,
            onValueChange = { updatePasswordInput(it) },
            enabled = !isLoading,
            passwordVisible = passwordVisible,
            onPasswordVisibilityChange = {
                togglePasswordVisibility()
            },
            isError = formState.hasError(PASSWORD_FIELD),
            errorMessage = formState.getErrorMessage(PASSWORD_FIELD)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(stringResource(R.string.confirm_password_text_field_label))
        PasswordOutlinedTextField(
            userInput = confirmPasswordInput,
            onValueChange = { updateConfirmPasswordInput(it) },
            enabled = !isLoading,
            passwordVisible = confirmPasswordVisible,
            onPasswordVisibilityChange = {
                toggleConfirmPasswordVisibility()
            },
            isError = formState.hasError(CONFIRM_PASSWORD_FIELD),
            errorMessage = formState.getErrorMessage(CONFIRM_PASSWORD_FIELD)
        )
        Spacer(modifier = Modifier.height(18.dp))
        Button(onClick = {
            onConfirmRegister()
        }, content = {
            Text(stringResource(R.string.register_confirm_button))
        }, enabled = !isLoading)
    }

}

@Composable
fun SuccessState(
    successMessage: String,
    resendVerificationUIState: ResendVerificationUIState,
    onResendVerification: () -> Unit
) {
    Column {
        Text(
            successMessage
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("Didn't receive an email?")
        if (resendVerificationUIState.isResendingInProgress) {
            Text("You can request another email in ${resendVerificationUIState.resendVerificationCooldown} seconds")
        } else {
            Text("You may request another verification")
        }
        CooldownButton(enabled = !resendVerificationUIState.isResendingInProgress, onClick = {
            onResendVerification()
        }, content = {
            Text("Request")
        })
    }
}