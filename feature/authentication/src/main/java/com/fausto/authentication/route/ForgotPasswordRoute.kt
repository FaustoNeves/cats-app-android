package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.ui.forgotpassword.screen.ForgotPasswordScreen
import com.fausto.authentication.ui.forgotpassword.viewmodel.ForgotPasswordViewModel

data object ForgotPasswordKey : NavKey

@Composable
fun ForgotPasswordRoute(
    viewModel: ForgotPasswordViewModel = hiltViewModel(), onBackAction: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    ForgotPasswordScreen(
        modifier = Modifier,
        state = state,
        isLoading = state.isLoading,
        emailUserInput = state.emailUserInput,
        onUpdateEmailUserInput = { viewModel.updateUserEmailInput(it) },
        onSendPasswordResetEmail = { viewModel.sendPasswordEmailVerification() },
        onBackAction = { onBackAction() },
        isSendPasswordResetEmailAvailable = state.isSendPasswordResetEmailAvailable,
    )
}