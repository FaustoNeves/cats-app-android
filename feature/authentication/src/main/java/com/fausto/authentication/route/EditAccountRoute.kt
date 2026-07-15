package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.editaccount.screen.EditAccountScreen
import com.fausto.authentication.ui.editaccount.viewmodel.EditAccountViewModel

@Composable
fun EditAccountRoute(
    modifier: Modifier = Modifier,
    editAccountViewModel: EditAccountViewModel,
    onBackButtonAction: () -> Unit,
) {
    val editAccountUIState by editAccountViewModel.editAccountUIState.collectAsStateWithLifecycle()
    EditAccountScreen(
        modifier = modifier,
        uiState = editAccountUIState,
        onBackButtonAction = onBackButtonAction,
        setShowConfirmDialog = { editAccountViewModel.setShowConfirmDialog() },
        onUpdateCredentials = { editAccountViewModel.updateCredentials() },
        updateCurrentEmailInput = { editAccountViewModel.updateCurrentEmailInput(it) },
        updateCurrentPasswordInput = { editAccountViewModel.updateCurrentPasswordInput(it) },
        changeCurrentPasswordVisibility = { editAccountViewModel.changeCurrentPasswordVisibility() },
        updateNewPasswordInput = { editAccountViewModel.updateNewPasswordInput(it) },
        changeNewPasswordVisibility = { editAccountViewModel.changeNewPasswordVisibility() },
        updateConfirmNewPasswordInput = { editAccountViewModel.updateConfirmNewPasswordInput(it) },
        changeConfirmNewPasswordVisibility = { editAccountViewModel.changeConfirmNewPasswordVisibility() },
    )
}