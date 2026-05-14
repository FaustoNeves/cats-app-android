package com.fausto.authentication.ui.forgotpassword.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.fausto.authentication.ui.forgotpassword.viewmodel.viewstate.ForgotPasswordUIState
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
) {
    Column(modifier = modifier.padding(start = 8.dp, end = 8.dp)) {
        LoadingOverlay(isLoading = isLoading, content = {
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
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { onSendPasswordResetEmail() }, content = {
                Text("Confirm")
            })
        })
    }
}