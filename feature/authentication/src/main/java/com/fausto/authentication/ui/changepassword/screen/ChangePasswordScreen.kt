package com.fausto.authentication.ui.changepassword.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.changepassword.viewmodel.viewstate.ChangePasswordUIState
import com.fausto.designsystem.components.IconBackButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay

@Composable
fun ChangePasswordScreen(
    modifier: Modifier = Modifier, uiState: ChangePasswordUIState, onBackButtonAction: () -> Unit
) {
    LoadingOverlay(
        isContentDisabled = uiState.isLoading
    ) {
        IconBackButton {
            onBackButtonAction()
        }
        Column(modifier = modifier.padding(8.dp)) {

        }
    }
}

@Composable
private fun LoadingState() {
    IndeterminateCircularIndicator()
}

@Composable
private fun ErrorState() {

}

@Composable
private fun SuccessState() {

}