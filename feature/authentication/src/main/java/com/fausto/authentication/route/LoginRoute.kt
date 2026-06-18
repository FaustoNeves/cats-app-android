package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.login.screen.LoginScreen
import com.fausto.authentication.ui.login.viewmodel.LoginViewModel

@Composable
fun LoginRoute(
    modifier: Modifier = Modifier,
    loginViewModel: LoginViewModel = hiltViewModel(),
    onLoginSuccess: () -> Unit,
    onRegister: () -> Unit,
    onForgotPassword: () -> Unit,
    onBackButtonAction: () -> Unit
) {
    val loginUIState by loginViewModel.loginUIState.collectAsStateWithLifecycle()
    val loginRedirectionUIState = loginViewModel.loginRedirectionUIState
    val lifecycleOwner = LocalLifecycleOwner.current
    LoginScreen(
        modifier = modifier,
        uiState = loginUIState,
        loginRedirectionUIState = loginRedirectionUIState,
        lifecycleOwner = lifecycleOwner,
        onLogin = { loginViewModel.login() },
        onLoginSuccess = { onLoginSuccess() },
        onRegister = onRegister,
        onForgotPassword = onForgotPassword,
        updateEmailInput = { loginViewModel.updateEmailInput(it) },
        updatePasswordInput = { loginViewModel.updatePasswordInput(it) },
        togglePasswordVisibility = { loginViewModel.togglePasswordVisibility() },
        onBackButtonAction = { onBackButtonAction() })
}