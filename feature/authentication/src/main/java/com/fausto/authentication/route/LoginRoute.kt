package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.flowWithLifecycle
import com.fausto.authentication.ui.login.screen.LoginScreen
import com.fausto.authentication.ui.login.viewmodel.LoginViewModel
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginUIChannel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow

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
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(loginUIState.loginUIChannel, lifecycleOwner) {
        loginUIState.loginUIChannel.receiveAsFlow().flowWithLifecycle(
            lifecycle = lifecycleOwner.lifecycle
        ).collectLatest { event ->
            when (event) {
                is LoginUIChannel.NavigateToAccountScreen -> onLoginSuccess()
            }
        }
    }

    LoginScreen(
        modifier = modifier,
        uiState = loginUIState,
        onLogin = { loginViewModel.login() },
        onLoginSuccess = { onLoginSuccess() },
        onRegister = onRegister,
        onForgotPassword = onForgotPassword,
        updateEmailInput = { loginViewModel.updateEmailInput(it) },
        updatePasswordInput = { loginViewModel.updatePasswordInput(it) },
        togglePasswordVisibility = { loginViewModel.togglePasswordVisibility() },
        onBackButtonAction = { onBackButtonAction() })
}