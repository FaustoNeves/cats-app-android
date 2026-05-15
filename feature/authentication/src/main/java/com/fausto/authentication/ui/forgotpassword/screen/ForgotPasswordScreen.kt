package com.fausto.authentication.ui.forgotpassword.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.forgotpassword.viewmodel.viewstate.ForgotPasswordUIState
import com.fausto.designsystem.components.CooldownButton
import com.fausto.designsystem.components.IndeterminateCircularIndicator
import com.fausto.designsystem.components.LoadingOverlay
import com.fausto.designsystem.components.RegularOutlinedTextField

@Composable
fun ForgotPasswordScreen(
    modifier: Modifier = Modifier,
    state: ForgotPasswordUIState,
    isLoading: Boolean,
    emailUserInput: String,
    onUpdateEmailUserInput: (String) -> Unit,
    onSendPasswordResetEmail: () -> Unit,
    onBackAction: () -> Unit,
    isSendPasswordResetEmailAvailable: Boolean,
) {
    LoadingOverlay(isLoading = isLoading, content = {
        Column(modifier = modifier.padding(start = 8.dp, end = 8.dp)) {
            Icon(
                modifier = Modifier.clickable(onClick = {
                    onBackAction()
                }),
                imageVector = Icons.AutoMirrored.Default.ArrowBack,
                contentDescription = "Back action"
            )
            RegularOutlinedTextField(
                userInput = emailUserInput,
                onValueChange = onUpdateEmailUserInput,
                isEmailField = true,
            )
            Spacer(modifier = Modifier.height(8.dp))
            CooldownButton(enabled = isSendPasswordResetEmailAvailable, onClick = {
                onSendPasswordResetEmail()
            }, content = {
                Text("Confirm")
            })
            if (state.isLoading) LoadingState()
            state.successMessage?.let {
                SuccessState(it)
            }
            state.errorMessage?.let {
                ErrorState(it)
            }
        }
    })
}

@Composable
fun LoadingState() {
    IndeterminateCircularIndicator()
}

@Composable
fun SuccessState(successMessage: String) {
    Text(successMessage)
}

@Composable
fun ErrorState(errorMessage: String) {
    Text(errorMessage)
}