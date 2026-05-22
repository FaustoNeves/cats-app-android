package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.ui.resetpassword.screen.ResetPasswordScreen
import com.fausto.deeplink.NavDeepLinkRecipeKey
import kotlinx.serialization.Serializable

val RESET_PASSWORD_DEEP_LINK_URL =
    "catsapp://auth/reset-password" + "?${ResetPasswordKey::token.name}={${ResetPasswordKey::token.name}}"

@Serializable
data class ResetPasswordKey(val token: String? = null) : NavDeepLinkRecipeKey {
    override val name: String = "reset-password"
    override val parent: NavKey = AccountKey
    override val deeplinkUrl: String = RESET_PASSWORD_DEEP_LINK_URL
}

@Composable
fun ResetPasswordRoute(accessToken: String?) {
    ResetPasswordScreen(accessToken = accessToken)
}