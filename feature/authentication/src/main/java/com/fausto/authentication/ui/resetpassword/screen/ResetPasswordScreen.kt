package com.fausto.authentication.ui.resetpassword.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.resetpassword.viewmodel.viewstate.ResetPasswordUIState
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.PasswordOutlinedTextField

@Composable
fun ResetPasswordScreen(
    modifier: Modifier = Modifier,
    uiState: ResetPasswordUIState,
    updatePasswordInput: (String) -> Unit,
    updateConfirmPasswordInput: (String) -> Unit,
    togglePasswordVisibility: () -> Unit,
    toggleConfirmPasswordVisibility: () -> Unit,
    onConfirmResetPassword: () -> Unit,
) {
    Text("É isso mesmo, é tudo uma loucura")
    /**
     * Passar o token na requisição"
     * */
    LoadingOverlay(isContentEnabled = uiState.isLoading, content = {
        Column(modifier = modifier.padding(8.dp)) {
            PasswordOutlinedTextField(
                modifier = Modifier,
                userInput = uiState.passwordInput,
                onValueChange = updatePasswordInput,
                passwordVisible = uiState.isPasswordVisible,
                onPasswordVisibilityChange = {
                    togglePasswordVisibility()
                })
            Spacer(modifier = Modifier.height(8.dp))
            PasswordOutlinedTextField(
                modifier = Modifier,
                userInput = uiState.confirmPasswordInput,
                onValueChange = updateConfirmPasswordInput,
                passwordVisible = uiState.isConfirmPasswordVisible,
                onPasswordVisibilityChange = {
                    toggleConfirmPasswordVisibility()
                })
            Button(onClick = { onConfirmResetPassword() }, content = { Text("Confirm") })
        }
    })
}