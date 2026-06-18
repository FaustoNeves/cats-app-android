package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.register.screen.RegisterScreen
import com.fausto.authentication.ui.register.viewmodel.RegisterViewModel

@Composable
fun RegisterRoute(
    modifier: Modifier = Modifier,
    registerViewModel: RegisterViewModel = hiltViewModel(),
    onBackButtonAction: () -> Unit,
) {
    val registerUIState by registerViewModel.registerViewState.collectAsStateWithLifecycle()
    RegisterScreen(
        modifier = modifier,
        uiState = registerUIState,
        onConfirmRegister = {
            registerViewModel.register()
        },
        onResendVerification = {
            registerViewModel.resendVerificationEmail()
        },
        updateEmailInput = { registerViewModel.updateEmailInput(it) },
        updatePasswordInput = { registerViewModel.updatePasswordInput(it) },
        updateConfirmPasswordInput = { registerViewModel.updateConfirmPasswordInput(it) },
        togglePasswordVisibility = { registerViewModel.togglePasswordVisibility() },
        toggleConfirmPasswordVisibility = { registerViewModel.toggleConfirmPasswordVisibility() },
        onBackButtonAction = { onBackButtonAction() })
}