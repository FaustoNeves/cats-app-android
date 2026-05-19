package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.ui.forgotpassword.screen.ForgotPasswordScreen
import com.fausto.authentication.ui.forgotpassword.viewmodel.ForgotPasswordViewModel
import kotlinx.serialization.Serializable

@Serializable
data object ForgotPasswordKey : NavKey

@Composable
fun ForgotPasswordRoute(
    modifier: Modifier = Modifier,
    viewModel: ForgotPasswordViewModel = hiltViewModel(),
    onBackAction: () -> Unit
) {
    val forgotPasswordUIState by viewModel.forgotPasswordUIState.collectAsStateWithLifecycle()
    ForgotPasswordScreen(
        modifier = modifier,
        uiState = forgotPasswordUIState,
        onUpdateEmailUserInput = { viewModel.updateUserEmailInput(it) },
        onSendPasswordResetEmail = { viewModel.sendPasswordEmailVerification() },
        onBackAction = { onBackAction() },
    )
}