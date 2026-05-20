package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import com.fausto.authentication.ui.resetpassword.screen.ResetPasswordScreen
import com.fausto.deeplink.NavRecipeKey
import kotlinx.serialization.Serializable

@Serializable
data class ResetPasswordKey(
    val token: String? = null,
) : NavRecipeKey {
    override val name: String = "reset-password"
}

@Composable
fun ResetPasswordRoute() {
    ResetPasswordScreen()
}