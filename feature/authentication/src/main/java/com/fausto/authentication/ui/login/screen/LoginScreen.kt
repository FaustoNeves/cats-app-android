package com.fausto.authentication.ui.login.screen

import androidx.compose.foundation.clickable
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
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginUIState
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.texts.R

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    uiState: LoginUIState,
    isLoading: Boolean,
    onLogin: () -> Unit,
    onRegister: () -> Unit,
    onForgotPassword: () -> Unit,
    emailInput: String,
    updateEmailInput: (String) -> Unit,
    passwordInput: String,
    updatePasswordInput: (String) -> Unit,
    passwordVisible: Boolean,
    togglePasswordVisibility: () -> Unit,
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
            Text("Login")
            RegularOutlinedTextField(
                modifier = Modifier,
                userInput = emailInput,
                onValueChange = { updateEmailInput(it) },
                isEmailField = true,
            )
            Spacer(modifier = Modifier.height(8.dp))
            PasswordOutlinedTextField(
                modifier = Modifier,
                userInput = passwordInput,
                onValueChange = { updatePasswordInput(it) },
                passwordVisible = passwordVisible,
                onPasswordVisibilityChange = {
                    togglePasswordVisibility()
                })
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { onLogin() }, content = {
                Text("Log in")
            })
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                modifier = Modifier.clickable { onRegister() }, text = "Don't have an account yet?"
            )
            Text(
                modifier = Modifier.clickable { onForgotPassword() }, text = "Forgot your password?"
            )
            Spacer(modifier = Modifier.height(4.dp))
            if (uiState.errorMessage != null) Text(uiState.errorMessage)
            if (uiState.successMessage != null) Text(uiState.successMessage)
            if (uiState.isLoading) IndeterminateCircularIndicator()
        }
    })
}