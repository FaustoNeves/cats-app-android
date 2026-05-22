package com.fausto.authentication.ui.resetpassword.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ResetPasswordScreen(modifier: Modifier = Modifier, accessToken: String?) {
    Text("É isso mesmo, é loucura $accessToken")
}