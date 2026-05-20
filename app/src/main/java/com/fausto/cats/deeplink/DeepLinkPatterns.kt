package com.fausto.cats.deeplink

import androidx.core.net.toUri
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.route.ResetPasswordKey
import com.fausto.deeplink.DeepLinkPattern

val RESET_PASSWORD = "catsapp://auth/reset-password?${ResetPasswordKey::token}"

val deepLinkPatterns: List<DeepLinkPattern<out NavKey>> = listOf(
//    "https://www.nav3recipes.com/home"
//    DeepLinkPattern(HomeKey.serializer(), (URL_HOME_EXACT).toUri()),
    /**"catsapp://auth/reset-password?token=abc123"*/
    DeepLinkPattern(ResetPasswordKey.serializer(), (RESET_PASSWORD).toUri()),
)