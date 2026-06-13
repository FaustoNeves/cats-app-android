package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.resetpassword.screen.ResetPasswordScreen
import com.fausto.authentication.ui.resetpassword.viewmodel.ResetPasswordViewModel

@Composable
fun ResetPasswordRoute(
    modifier: Modifier = Modifier,
    resetPasswordViewModel: ResetPasswordViewModel,
    onBackAction: () -> Unit
) {
    val resetPasswordUIState by resetPasswordViewModel.resetPasswordUIState.collectAsStateWithLifecycle()
    val formState by resetPasswordViewModel.formState.collectAsStateWithLifecycle()
    ResetPasswordScreen(
        modifier = modifier,
        uiState = resetPasswordUIState,
        formState = formState,
        updatePasswordInput = { resetPasswordViewModel.updatePasswordInput(it) },
        updateConfirmPasswordInput = { resetPasswordViewModel.updateConfirmPasswordInput(it) },
        togglePasswordVisibility = { resetPasswordViewModel.togglePasswordVisibility() },
        toggleConfirmPasswordVisibility = { resetPasswordViewModel.toggleConfirmPasswordVisibility() },
        onConfirmResetPassword = {
            resetPasswordViewModel.resetPassword()
        },
        onBackAction = { onBackAction() })
}