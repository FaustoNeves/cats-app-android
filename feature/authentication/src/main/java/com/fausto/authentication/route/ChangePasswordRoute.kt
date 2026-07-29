package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.changepassword.screen.ChangePasswordScreen
import com.fausto.authentication.ui.changepassword.viewmodel.ChangePasswordViewModel

@Composable
fun ChangePasswordRoute(
    modifier: Modifier = Modifier,
    changePasswordViewModel: ChangePasswordViewModel = hiltViewModel(),
    onBackButtonAction: () -> Unit
) {
    val changePasswordUIState by changePasswordViewModel.changePasswordUIState.collectAsStateWithLifecycle()
    ChangePasswordScreen(
        modifier = modifier,
        uiState = changePasswordUIState,
        onBackButtonAction = onBackButtonAction,
    )
}