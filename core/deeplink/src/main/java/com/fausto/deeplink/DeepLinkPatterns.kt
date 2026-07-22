package com.fausto.deeplink

import android.util.Log
import androidx.core.net.toUri
import androidx.navigation3.runtime.NavKey

//    TODO "catsapp://auth/invalid-link"
data class DeepLinkPatterns(val isAuthenticated: Boolean)

fun DeepLinkPatterns.deepLinkPatterns(): List<DeepLinkPattern<out NavKey>> = listOf(
    /**"catsapp://auth/reset-password?token=abc123"*/
    DeepLinkPattern(ResetPasswordKey.serializer(), (RESET_PASSWORD_DEEP_LINK_URL.toUri())),
    /**"catsapp://auth/login"*/
    DeepLinkPattern(LoginKey.serializer(), (LOGIN_DEEP_LINK_URL.toUri())),
    /**catsapp://auth/email-change-success*/
    DeepLinkPattern(
        if (isAuthenticated) {
            Log.e("DeepLinkPatterns", "isAuthenticated: $isAuthenticated ")
            AccountKey.serializer()
        } else {
            Log.e("DeepLinkPatterns", "isAuthenticated: $isAuthenticated ")
            LoginKey.serializer()
        }, EMAIL_CHANGE_SUCCESS_URL.toUri()
    )
)
