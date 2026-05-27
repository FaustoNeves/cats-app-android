package com.fausto.authentication.ui.resetpassword.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.resetpassword.viewmodel.viewstate.ResetPasswordUIState
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField

@Composable
fun ResetPasswordScreen(modifier: Modifier = Modifier, uiState: ResetPasswordUIState) {
    Text("É isso mesmo, é tudo uma loucura")
    LoadingOverlay(isContentEnabled = uiState.isLoading, content = {
        Column(modifier = modifier.padding(8.dp)) {
            PasswordOutlinedTextField(modifier = Modifier, userInput = uiState.passwordInput, ) { }
            PasswordOutlinedTextField() { }
        }
    })
}