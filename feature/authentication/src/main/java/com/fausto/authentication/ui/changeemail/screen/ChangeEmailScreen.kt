package com.fausto.authentication.ui.changeemail.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.changeemail.viewmodel.viewstate.ChangeEmailUIState
import com.fausto.designsystem.components.LoadingOverlay

@Composable
fun ChangeEmailScreen(modifier: Modifier = Modifier, uiState: ChangeEmailUIState) {
    LoadingOverlay(
        isContentDisabled = uiState.isLoading
    ) {
        Column(modifier = modifier.padding(8.dp)) {
            Text(uiState.currentEmail)
        }
    }
}