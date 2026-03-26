package com.fausto.authentication.ui.register.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.register.viewmodel.viewstate.RegisterViewState
import com.fausto.designsystem.components.IndeterminateCircularIndicator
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
    updatePasswordInput: (String) -> Unit
) {
    Text("email")
    RegularOutlinedTextField(
        modifier = Modifier.padding(start = 8.dp, end = 8.dp), userInput = emailInput,
        onSearch = { updateEmailInput(emailInput) }
    )
    Spacer(modifier = Modifier.height(6.dp))
    Text("password")
    RegularOutlinedTextField(
        modifier = Modifier.padding(start = 8.dp, end = 8.dp),
        userInput = emailInput, onSearch = { updatePasswordInput(passwordInput) }
    )
    Spacer(modifier = Modifier.height(18.dp))
    Button(onClick = {
        onConfirmRegister(emailInput, passwordInput)
    }, content = {
        Text("Register")
    })
}