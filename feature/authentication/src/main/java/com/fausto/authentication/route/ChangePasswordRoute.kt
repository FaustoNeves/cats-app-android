package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.changepassword.screen.ChangePasswordScreen
import com.fausto.authentication.ui.changepassword.viewmodel.ChangePasswordViewModel
import com.fausto.authentication.ui.changepassword.viewmodel.viewstate.ChangePasswordUIChannel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow

@Composable
fun ChangePasswordRoute(
    modifier: Modifier = Modifier,
    changePasswordViewModel: ChangePasswordViewModel = hiltViewModel(),
    onChangePassword: () -> Unit,
    onBackButtonAction: () -> Unit
) {
    val changePasswordUIState by changePasswordViewModel.changePasswordUIState.collectAsStateWithLifecycle()

    LaunchedEffect(changePasswordUIState.changePasswordUIChannel) {
        changePasswordUIState.changePasswordUIChannel.receiveAsFlow()
            .collectLatest { changePasswordUIChannel ->
                when (changePasswordUIChannel) {
                    ChangePasswordUIChannel.NavigateToAccountScreen -> onChangePassword()
                }
            }
    }

    ChangePasswordScreen(
        modifier = modifier,
        uiState = changePasswordUIState,
        updateInput = { input: String, field: String ->
            changePasswordViewModel.updateInput(
                input, field
            )
        },
        togglePasswordVisibility = { field -> changePasswordViewModel.togglePasswordVisibility(field) },
        changePassword = { changePasswordViewModel.changePassword() },
        onClearSession = { changePasswordViewModel.clearSession() },
        onBackButtonAction = onBackButtonAction,
    )
}