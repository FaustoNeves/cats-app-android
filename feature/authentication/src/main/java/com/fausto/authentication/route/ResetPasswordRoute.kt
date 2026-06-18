package com.fausto.authentication.route

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.resetpassword.screen.ResetPasswordScreen
import com.fausto.authentication.ui.resetpassword.viewmodel.ResetPasswordViewModel
import com.fausto.authentication.ui.resetpassword.viewmodel.viewstate.ResetPasswordUIChannel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.consumeAsFlow

@Composable
fun ResetPasswordRoute(
    modifier: Modifier = Modifier,
    resetPasswordViewModel: ResetPasswordViewModel,
    onResetPassword: () -> Unit,
    onBackButtonAction: () -> Unit,
    snackbarHostState: SnackbarHostState
) {
    val resetPasswordUIState by resetPasswordViewModel.resetPasswordUIState.collectAsStateWithLifecycle()
    val formState by resetPasswordViewModel.formState.collectAsStateWithLifecycle()
    val resetPasswordUIChannel =
        resetPasswordViewModel.resetPasswordUIChannel.consumeAsFlow()

    LaunchedEffect(resetPasswordUIChannel) {
        /**
         * Add token to retrofit header and login user
         * */
        resetPasswordUIChannel.collectLatest { event ->
            when (event) {
                is ResetPasswordUIChannel.DisplayResetPasswordNotification -> {
                    snackbarHostState.showSnackbar(
                        message = event.message
                    )
                    onResetPassword()
                }
            }
        }
    }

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
        onBackButtonAction = { onBackButtonAction() },
    )
}