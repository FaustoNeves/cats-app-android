package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.fausto.authentication.ui.register.screen.RegisterScreen
import com.fausto.authentication.ui.register.viewmodel.RegisterViewModel
import kotlinx.serialization.Serializable

@Serializable
data object RegisterRoute

fun NavGraphBuilder.registerScreen(modifier: Modifier, backButtonAction: () -> Unit) {
    composable<RegisterRoute>(content = {
        RegisterRouteContent(modifier = modifier, backButtonAction = backButtonAction)
    })
}

@Composable
fun RegisterRouteContent(
    modifier: Modifier,
    backButtonAction: () -> Unit,
    registerViewModel: RegisterViewModel = hiltViewModel()
) {
    val registerUIState by registerViewModel.registerViewState.collectAsStateWithLifecycle()
    val formState by registerViewModel.formState.collectAsStateWithLifecycle()
    RegisterScreen(
        modifier = modifier,
        uiState = registerUIState,
        formState = formState,
        onConfirmRegister = {
            registerViewModel.register()
        },
        onResendVerification = {
            registerViewModel.resendVerificationEmail()
        },
        emailInput = registerUIState.emailInput,
        updateEmailInput = { registerViewModel.updateEmailInput(it) },
        passwordInput = registerUIState.passwordInput,
        updatePasswordInput = { registerViewModel.updatePasswordInput(it) },
        passwordVisible = registerUIState.isPasswordVisible,
        togglePasswordVisibility = { registerViewModel.togglePasswordVisibility() },
        isLoading = registerUIState.isLoading,
        resendVerificationState = registerUIState.resendVerificationUIState,
        backButtonAction = { backButtonAction() })
}