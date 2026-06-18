package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.forgotpassword.screen.ForgotPasswordScreen
import com.fausto.authentication.ui.forgotpassword.viewmodel.ForgotPasswordViewModel

@Composable
fun ForgotPasswordRoute(
    modifier: Modifier = Modifier,
    viewModel: ForgotPasswordViewModel = hiltViewModel(),
    onBackButtonAction: () -> Unit
) {
    val forgotPasswordUIState by viewModel.forgotPasswordUIState.collectAsStateWithLifecycle()
    ForgotPasswordScreen(
        modifier = modifier,
        uiState = forgotPasswordUIState,
        onUpdateEmailUserInput = { viewModel.updateUserEmailInput(it) },
        onSendPasswordResetEmail = { viewModel.sendPasswordEmailVerification() },
        onBackButtonAction = { onBackButtonAction() },
    )
}