package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fausto.authentication.ui.changeemail.screen.ChangeEmailScreen
import com.fausto.authentication.ui.changeemail.viewmodel.ChangeEmailViewModel
import com.fausto.authentication.ui.changeemail.viewmodel.viewstate.ChangeEmailUIState

@Composable
fun ChangeEmailRoute(changeEmailViewModel: ChangeEmailViewModel) {
    val changeEmailUIState: ChangeEmailUIState by changeEmailViewModel.changeEmailUIState.collectAsStateWithLifecycle()
    ChangeEmailScreen(uiState = changeEmailUIState)
}