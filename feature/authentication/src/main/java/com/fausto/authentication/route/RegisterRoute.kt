package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.ui.register.screen.RegisterScreen
import com.fausto.authentication.ui.register.viewmodel.RegisterViewModel
import kotlinx.serialization.Serializable

@Serializable
data object RegisterKey : NavKey

@Composable
fun RegisterRoute(
    modifier: Modifier = Modifier,
    registerViewModel: RegisterViewModel = hiltViewModel(),
    backButtonAction: () -> Unit,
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
        confirmPasswordInput = registerUIState.confirmPasswordInput,
        updateConfirmPasswordInput = { registerViewModel.updateConfirmPasswordInput(it) },
        passwordVisible = registerUIState.isPasswordVisible,
        confirmPasswordVisible = registerUIState.isConfirmPasswordVisible,
        togglePasswordVisibility = { registerViewModel.togglePasswordVisibility() },
        toggleConfirmPasswordVisibility = { registerViewModel.toggleConfirmPasswordVisibility() },
        isLoading = registerUIState.isLoading,
        resendVerificationState = registerUIState.resendVerificationUIState,
        backButtonAction = { backButtonAction() })
}