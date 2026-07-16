package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.editaccount.screen.EditAccountScreen
import com.fausto.authentication.ui.editaccount.viewmodel.EditAccountViewModel
import com.fausto.authentication.ui.editaccount.viewmodel.viewstate.EditAccountUIState

@Composable
fun EditAccountRoute(
    modifier: Modifier = Modifier,
    editAccountViewModel: EditAccountViewModel,
    onBackButtonAction: () -> Unit,
    onChangeEmailAction: (String) -> Unit,
    onChangePasswordAction: () -> Unit,
) {
    val uiState: EditAccountUIState by editAccountViewModel.editAccountUIState.collectAsStateWithLifecycle()
    EditAccountScreen(
        modifier = modifier,
        uiState = uiState,
        onBackButtonAction = onBackButtonAction,
        onChangeEmailAction = onChangeEmailAction,
        onChangePasswordAction = onChangePasswordAction,
    )
}