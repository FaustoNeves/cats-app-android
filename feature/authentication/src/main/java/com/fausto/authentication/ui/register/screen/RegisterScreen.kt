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
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularOutlinedTextField

@Composable
internal fun RegisterScreen(
    modifier: Modifier = Modifier,
    registerViewState: RegisterViewState,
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
        when (registerViewState) {
            is RegisterViewState.Initial -> InitialState(
                onConfirmRegister,
                emailInput,
                updateEmailInput,
                passwordInput,
                updatePasswordInput,
                passwordVisible,
                togglePasswordVisibility
            )

            is RegisterViewState.Error -> {
                Text(registerViewState.errorMessage)
            }

            is RegisterViewState.Loading -> {
                IndeterminateCircularIndicator()
            }

            is RegisterViewState.Success -> {
                Text(registerViewState.successMessage)
            }
        }
    }
}

@Composable
private fun InitialState(
    onConfirmRegister: (String, String) -> Unit,
    emailInput: String,
    updateEmailInput: (String) -> Unit,
    passwordInput: String,
    updatePasswordInput: (String) -> Unit,
    passwordVisible: Boolean,
    togglePasswordVisibility: (Boolean) -> Unit,
) {
    Text(stringResource(R.string.email_text_field_label))
    RegularOutlinedTextField(
        modifier = Modifier.padding(start = 8.dp, end = 8.dp),
        userInput = emailInput,
        onValueChange = { updateEmailInput(it) })
    Spacer(modifier = Modifier.height(6.dp))
    Text(stringResource(R.string.password_text_field_label))
    PasswordOutlinedTextField(
        modifier = Modifier.padding(start = 8.dp, end = 8.dp),
        userInput = passwordInput,
        onValueChange = { updatePasswordInput(it) },
        passwordVisible = passwordVisible,
        onPasswordVisibilityChange = {
            togglePasswordVisibility(passwordVisible)
        })
    Spacer(modifier = Modifier.height(18.dp))
    Button(onClick = {
        onConfirmRegister(emailInput, passwordInput)
    }, content = {
        Text(stringResource(R.string.register_confirm_button))
    })
}