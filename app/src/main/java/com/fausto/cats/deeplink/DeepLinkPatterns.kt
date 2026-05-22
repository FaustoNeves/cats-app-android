package com.fausto.cats.deeplink

import androidx.core.net.toUri
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.route.RESET_PASSWORD_DEEP_LINK_URL
import com.fausto.authentication.route.ResetPasswordKey
import com.fausto.deeplink.DeepLinkPattern

val deepLinkPatterns: List<DeepLinkPattern<out NavKey>> = listOf(
    /**"catsapp://auth/reset-password?token=abc123"*/
    DeepLinkPattern(ResetPasswordKey.serializer(), (RESET_PASSWORD_DEEP_LINK_URL.toUri())),
)