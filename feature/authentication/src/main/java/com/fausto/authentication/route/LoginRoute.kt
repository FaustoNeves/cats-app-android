package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.fausto.authentication.ui.login.screen.LoginScreen
import com.fausto.authentication.ui.login.viewmodel.LoginViewModel
import kotlinx.serialization.Serializable

@Serializable
data object LoginRoute

fun NavController.navigateToRegisterScreen() {
    navigate(route = RegisterRoute)
}

fun NavGraphBuilder.loginScreen(modifier: Modifier, onRegister: () -> Unit) {
    composable<LoginRoute> {
        LoginContent(modifier, onRegister = onRegister)
    }
}

@Composable
fun LoginContent(
    modifier: Modifier, loginViewModel: LoginViewModel = hiltViewModel(), onRegister: () -> Unit
) {
    val loginUIState by loginViewModel.loginUIState.collectAsStateWithLifecycle()
    LoginScreen(
        modifier = modifier,
        uiState = loginUIState,
        isLoading = loginUIState.isLoading,
        onLogin = { loginViewModel.login() },
        onRegister = onRegister,
        emailInput = loginUIState.emailInput,
        updateEmailInput = { loginViewModel.updateEmailInput(it) },
        passwordInput = loginUIState.passwordInput,
        updatePasswordInput = { loginViewModel.updatePasswordInput(it) },
        passwordVisible = loginUIState.isPasswordVisible,
        togglePasswordVisibility = { loginViewModel.togglePasswordVisibility() },
        displayToken = { loginViewModel.getToken() }
    )
}