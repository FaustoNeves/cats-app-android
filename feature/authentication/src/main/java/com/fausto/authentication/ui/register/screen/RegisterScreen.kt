package com.fausto.authentication.ui.register.screen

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
import com.fausto.texts.R
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterUIState
import com.fausto.authentication.ui.register.viewmodel.viewstate.ResendVerificationUIState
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
    onConfirmRegister: (String, String) -> Unit,
    emailInput: String,
    passwordInput: String,
    updateEmailInput: (String) -> Unit,
    updatePasswordInput: (String) -> Unit,
    passwordVisible: Boolean,
    togglePasswordVisibility: () -> Unit,
    isLoading: Boolean,
    resendVerificationState: ResendVerificationUIState,
    onResendVerification: () -> Unit,
) {
    LoadingOverlay(isLoading = isLoading, content = {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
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
                    passwordVisible,
                    togglePasswordVisibility,
                    isLoading
                )
            }
            if (uiState.isLoading) IndeterminateCircularIndicator()
            if (uiState.error != null) Text(uiState.error.errorMessage)
            else if (uiState.successMessage != null) {
                SuccessState(uiState.successMessage, resendVerificationState, onResendVerification)
            }
        }
    })
}

@Composable
private fun SetForms(
    formState: FormState,
    onConfirmRegister: (String, String) -> Unit,
    emailInput: String,
    updateEmailInput: (String) -> Unit,
    passwordInput: String,
    updatePasswordInput: (String) -> Unit,
    passwordVisible: Boolean,
    togglePasswordVisibility: () -> Unit,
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
        Spacer(modifier = Modifier.height(18.dp))
        Button(onClick = {
            onConfirmRegister(emailInput, passwordInput)
        }, content = {
            Text(stringResource(R.string.register_confirm_button))
        }, enabled = !isLoading)
    }

}

@Composable
fun SuccessState(
    successMessage: String,
    resendVerificationUIState: ResendVerificationUIState?,
    onResendVerification: () -> Unit
) {
    Column {
        Text(
            successMessage
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("Didn't receive an email?")
        if (resendVerificationUIState?.resendVerificationCooldown != resendVerificationUIState?.resendVerificationStartsAt) {
            Text("You can request another email in ${resendVerificationUIState?.resendVerificationCooldown} seconds")
        } else {
            Text("You may request another verification")
        }
        CooldownButton(cooldown = resendVerificationUIState?.resendVerificationCooldown, onClick = {
            onResendVerification()
        }, content = {
            Text("Request")
        })
    }
}
