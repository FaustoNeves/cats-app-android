package com.fausto.authentication.ui.login.screen

import androidx.compose.foundation.clickable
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.flowWithLifecycle
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginRedirectionUIState
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginUIState
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField
import com.fausto.designsystem.components.RegularOutlinedTextField
import com.fausto.texts.R
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    uiState: LoginUIState,
    loginRedirectionUIState: Flow<LoginRedirectionUIState>,
    lifecycleOwner: LifecycleOwner,
    isLoading: Boolean,
    onLogin: () -> Unit,
    onLoginSuccess: () -> Unit,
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
    LoadingOverlay(isContentEnabled = isLoading, content = {
        Column(
            modifier = modifier.padding(8.dp)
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
            if (uiState.errorMessage != null) ErrorState(uiState.errorMessage)
            if (uiState.isAuthenticated) SuccessState(
                loginRedirectionUIState, lifecycleOwner, onLoginSuccess
            )
            if (uiState.isLoading) IndeterminateCircularIndicator()
        }
    })
}

@Composable
private fun ErrorState(errorMessage: String) {
    Text(errorMessage)
}

@Composable
private fun SuccessState(
    loginRedirectionUIState: Flow<LoginRedirectionUIState>,
    lifecycleOwner: LifecycleOwner,
    onLoginSuccess: () -> Unit
) {
    LaunchedEffect(loginRedirectionUIState, lifecycleOwner) {
        loginRedirectionUIState.flowWithLifecycle(
            lifecycle = lifecycleOwner.lifecycle
        ).collectLatest { event ->
            when (event) {
                is LoginRedirectionUIState.NavigateToAccountScreen -> onLoginSuccess()
            }
        }
    }
}