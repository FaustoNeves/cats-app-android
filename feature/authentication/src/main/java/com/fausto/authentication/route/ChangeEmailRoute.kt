package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.changeemail.screen.ChangeEmailScreen
import com.fausto.authentication.ui.changeemail.viewmodel.ChangeEmailViewModel
import com.fausto.authentication.ui.changeemail.viewmodel.viewstate.ChangeEmailUIState

@Composable
fun ChangeEmailRoute(changeEmailViewModel: ChangeEmailViewModel, onBackButtonAction: () -> Unit) {
    val changeEmailUIState: ChangeEmailUIState by changeEmailViewModel.changeEmailUIState.collectAsStateWithLifecycle()
    ChangeEmailScreen(
        uiState = changeEmailUIState,
        onBackButtonAction = onBackButtonAction,
        updateEmailInput = { changeEmailViewModel.updateEmailInput(it) },
        updatePasswordInput = { changeEmailViewModel.updatePasswordInput(it) },
        onChangeEmail = { changeEmailViewModel.changeEmail() },
        togglePasswordVisibility = { changeEmailViewModel.togglePasswordVisibility() },
        onClearSession = { changeEmailViewModel.clearSession() })
}