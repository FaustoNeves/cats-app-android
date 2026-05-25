package com.fausto.cats.deeplink

import androidx.core.net.toUri
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.route.LOGIN_DEEP_LINK_URL
import com.fausto.authentication.route.LoginKey
import com.fausto.authentication.route.RESET_PASSWORD_DEEP_LINK_URL
import com.fausto.authentication.route.ResetPasswordKey
import com.fausto.deeplink.DeepLinkPattern

//    "catsapp://auth/verification-success/token=$token"
//    "catsapp:auth/verification-expired"
//    "catsapp://auth/verification-invalid"
//    "catsapp://auth/verification-error"
//    "catsapp://auth/reset-password?token=abc123"

val deepLinkPatterns: List<DeepLinkPattern<out NavKey>> = listOf(
    /**"catsapp://auth/reset-password?token=abc123"*/
    DeepLinkPattern(ResetPasswordKey.serializer(), (RESET_PASSWORD_DEEP_LINK_URL.toUri())),
    /**"catsapp://auth/login"*/
    DeepLinkPattern(LoginKey.serializer(), (LOGIN_DEEP_LINK_URL.toUri())),
)