package com.fausto.authentication.ui.register.screen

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
import com.fausto.texts.R
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterViewState
import com.fausto.common.constants.EMAIL_FIELD
import com.fausto.common.constants.PASSWORD_FIELD
import com.fausto.common.result.FormFieldErrorMessage
import com.fausto.common.state.FormState
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularOutlinedTextField

@Composable
internal fun RegisterScreen(
    modifier: Modifier = Modifier,
    registerViewState: RegisterViewState,
    formState: FormState,
    onConfirmRegister: (String, String) -> Unit,
    emailInput: String,
    passwordInput: String,
    updateEmailInput: (String) -> Unit,
    updatePasswordInput: (String) -> Unit,
    passwordVisible: Boolean,
    togglePasswordVisibility: (Boolean) -> Unit,
) {
    Column(
        modifier = modifier.padding(12.dp)
    ) {
        Text("Register Screen")
        Spacer(modifier = Modifier.height(18.dp))
        if (registerViewState.isLoading) IndeterminateCircularIndicator()
        else {
            SetForms(
                formState,
                onConfirmRegister,
                emailInput,
                updateEmailInput,
                passwordInput,
                updatePasswordInput,
                passwordVisible,
                togglePasswordVisibility,
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        registerViewState.error?.errorMessage?.let { errorMessage -> Text(errorMessage) }
        registerViewState.successMessage?.let { successMessage -> Text(successMessage) }
    }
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
    togglePasswordVisibility: (Boolean) -> Unit,
) {

    val emailErrorState = formState.hasError(EMAIL_FIELD)
    val emailErrorMessage = formState.getErrorMessage(EMAIL_FIELD)
    val passwordErrorState = formState.hasError(PASSWORD_FIELD)
    val passwordErrorMessage = formState.getErrorMessage(PASSWORD_FIELD)

    Text(stringResource(R.string.email_text_field_label))
    RegularOutlinedTextField(
        userInput = emailInput,
        onValueChange = { updateEmailInput(it) },
        isError = emailErrorState,
        errorMessage = emailErrorMessage
    )
    Spacer(modifier = Modifier.height(6.dp))
    Text(stringResource(R.string.password_text_field_label))
    PasswordOutlinedTextField(
        userInput = passwordInput,
        onValueChange = { updatePasswordInput(it) },
        passwordVisible = passwordVisible,
        onPasswordVisibilityChange = {
            togglePasswordVisibility(passwordVisible)
        },
        isError = passwordErrorState,
        errorMessage = passwordErrorMessage
    )
    Spacer(modifier = Modifier.height(18.dp))
    Button(onClick = {
        onConfirmRegister(emailInput, passwordInput)
    }, content = {
        Text(stringResource(R.string.register_confirm_button))
    })
}