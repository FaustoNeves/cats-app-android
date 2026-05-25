package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.ui.login.screen.LoginScreen
import com.fausto.authentication.ui.login.viewmodel.LoginViewModel
import com.fausto.deeplink.NavDeepLinkRecipeKey
import kotlinx.serialization.Serializable

const val LOGIN_DEEP_LINK_URL = "catsapp://auth/login"

@Serializable
data object LoginKey : NavDeepLinkRecipeKey {
    override val parent: NavKey = AccountKey
    override val deeplinkUrl: String = LOGIN_DEEP_LINK_URL
    override val name: String = "login"
}

@Composable
fun LoginRoute(
    modifier: Modifier = Modifier,
    loginViewModel: LoginViewModel = hiltViewModel(),
    onRegister: () -> Unit,
    onForgotPassword: () -> Unit,
    backButtonAction: () -> Unit
) {
    val loginUIState by loginViewModel.loginUIState.collectAsStateWithLifecycle()
    LoginScreen(
        modifier = modifier,
        uiState = loginUIState,
        isLoading = loginUIState.isLoading,
        onLogin = { loginViewModel.login() },
        onRegister = onRegister,
        onForgotPassword = onForgotPassword,
        emailInput = loginUIState.emailInput,
        updateEmailInput = { loginViewModel.updateEmailInput(it) },
        passwordInput = loginUIState.passwordInput,
        updatePasswordInput = { loginViewModel.updatePasswordInput(it) },
        passwordVisible = loginUIState.isPasswordVisible,
        togglePasswordVisibility = { loginViewModel.togglePasswordVisibility() },
        backButtonAction = { backButtonAction() })
}