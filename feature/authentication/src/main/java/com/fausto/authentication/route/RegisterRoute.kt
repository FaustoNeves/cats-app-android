package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.fausto.authentication.ui.register.screen.RegisterScreen
import com.fausto.authentication.ui.register.viewmodel.RegisterViewModel
import kotlinx.serialization.Serializable

@Serializable
data object RegisterRoute

fun NavGraphBuilder.registerScreen(modifier: Modifier) {
    composable<RegisterRoute>(content = {
        RegisterRouteContent(modifier = modifier)
    })
}

@Composable
fun RegisterRouteContent(
    modifier: Modifier, registerViewModel: RegisterViewModel = hiltViewModel()
) {
    val registerUIState by registerViewModel.registerViewState.collectAsState()
    val formState by registerViewModel.formState.collectAsState()
    RegisterScreen(
        modifier = modifier,
        uiState = registerUIState,
        formState = formState,
        onConfirmRegister = { emailInput, passwordInput ->
            registerViewModel.register(
                emailInput, passwordInput
            )
        },
        onResendVerification = { registerViewModel.resendVerificationEmail()
        },
        emailInput = registerUIState.emailInput,
        updateEmailInput = { registerViewModel.updateEmailInput(it) },
        passwordInput = registerUIState.passwordInput,
        updatePasswordInput = { registerViewModel.updatePasswordInput(it) },
        passwordVisible = registerUIState.isPasswordVisible,
        togglePasswordVisibility = { registerViewModel.togglePasswordVisibility() },
        isLoading = registerUIState.isLoading,
        resendVerificationState = registerUIState.resendVerificationUIState
    )
}