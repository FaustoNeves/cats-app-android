package com.fausto.cats.deeplink

object DeepLinkParser {
    fun parse(uri: String?): DeepLink? {
        if (uri == null) return null

        return when {
            uri == "${appScheme}://${authContext}/verification-success" -> DeepLink.VerificationSuccess

            uri == "${appScheme}://${authContext}/verification-expired" -> DeepLink.VerificationExpired

            uri == "${appScheme}://${authContext}/verification-invalid" -> DeepLink.VerificationInvalid

            uri == "${appScheme}://${authContext}/verification-error" -> DeepLink.VerificationError

            uri.startsWith("${appScheme}://${authContext}reset-password") -> {
                val token = uri.substringAfter("token=", "")
                if (token.isNotEmpty()) {
                    DeepLink.ResetPassword(token)
                } else null
            }

            else -> null
        }
    }
}

const val appScheme = "catsapp"
const val authContext = "auth"