package com.fausto.authentication.route

import androidx.browser.customtabs.CustomTabsIntent
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.net.toUri
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.flowWithLifecycle
import com.fausto.authentication.ui.login.screen.LoginScreen
import com.fausto.authentication.ui.login.viewmodel.LoginViewModel
import com.fausto.authentication.ui.login.viewmodel.viewstate.LoginUIChannel
import com.fausto.texts.R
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
    val context = LocalContext.current
    val accountVerifiedMessage = stringResource(R.string.login_account_verified_snackbar)
    val emailVerifiedMessage = stringResource(R.string.login_email_verified_snackbar)
    LaunchedEffect(loginUIState.loginUIChannel, lifecycleOwner) {
        loginUIState.loginUIChannel.receiveAsFlow().flowWithLifecycle(
            lifecycle = lifecycleOwner.lifecycle
        ).collectLatest { event ->
            when (event) {
                is LoginUIChannel.NavigateToAccountScreen -> onLoginSuccess()
                is LoginUIChannel.DisplayAccountVerifiedSnackbar -> {
                    snackbarHostState.showSnackbar(
                        message = accountVerifiedMessage,
                        withDismissAction = true,
                        duration = SnackbarDuration.Short
                    )
                }

                is LoginUIChannel.DisplayEmailChangeSuccessSnackbar -> {
                    snackbarHostState.showSnackbar(
                        message = emailVerifiedMessage,
                        withDismissAction = true,
                        duration = SnackbarDuration.Short
                    )
                }

                is LoginUIChannel.OpenOAuthBrowser -> {
                    CustomTabsIntent.Builder().build().launchUrl(context, event.url.toUri())
                }
            }
        }
    }

    LoginScreen(
        modifier = modifier,
        uiState = loginUIState,
        onLogin = { loginViewModel.login() },
        onLoginOAuth = {
            loginViewModel.onLoginOAuth()
        },
        onRegister = onRegister,
        onForgotPassword = onForgotPassword,
        updateEmailInput = { loginViewModel.updateEmailInput(it) },
        updatePasswordInput = { loginViewModel.updatePasswordInput(it) },
        togglePasswordVisibility = { loginViewModel.togglePasswordVisibility() },
        onBackButtonAction = { onBackButtonAction() },
    )
}