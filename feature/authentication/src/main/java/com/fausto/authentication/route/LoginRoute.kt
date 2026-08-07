package com.fausto.authentication.route

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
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
    loginViewModel: LoginViewModel,
    onLoginSuccess: () -> Unit,
    onRegister: () -> Unit,
    onForgotPassword: () -> Unit,
    onBackButtonAction: () -> Unit,
    snackbarHostState: SnackbarHostState
) {
    val loginUIState by loginViewModel.loginUIState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(loginUIState.loginUIChannel, lifecycleOwner) {
        loginUIState.loginUIChannel.receiveAsFlow().flowWithLifecycle(
            lifecycle = lifecycleOwner.lifecycle
        ).collectLatest { event ->
            when (event) {
                is LoginUIChannel.NavigateToAccountScreen -> onLoginSuccess()
                is LoginUIChannel.DisplayAccountVerifiedSnackbar -> {
                    snackbarHostState.showSnackbar(
                        message = "Account successfully verified",
                        withDismissAction = true,
                        duration = SnackbarDuration.Short
                    )
                }

                is LoginUIChannel.DisplayEmailChangeSuccessSnackbar -> {
                    snackbarHostState.showSnackbar(
                        message = "Email successfully verified",
                        withDismissAction = true,
                        duration = SnackbarDuration.Short
                    )

                }
            }
        }
    }

    LoginScreen(
        modifier = modifier,
        uiState = loginUIState,
        onLogin = { loginViewModel.login() },
        onRegister = onRegister,
        onForgotPassword = onForgotPassword,
        updateEmailInput = { loginViewModel.updateEmailInput(it) },
        updatePasswordInput = { loginViewModel.updatePasswordInput(it) },
        togglePasswordVisibility = { loginViewModel.togglePasswordVisibility() },
        onBackButtonAction = { onBackButtonAction() },
    )
}