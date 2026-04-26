package com.fausto.cats.deeplink

object DeepLinkParser {
    fun parse(uri: String?): DeepLink? {
        if (uri == null) return null

        return when {
            uri.startsWith("${appScheme}://${authContext}/verification-success") -> {
                val token = extractTokenFromUri(uri)
                token?.let { DeepLink.VerificationSuccess(it) }
            }

            uri == "${appScheme}://${authContext}/verification-expired" -> DeepLink.VerificationExpired

            uri == "${appScheme}://${authContext}/verification-invalid" -> DeepLink.VerificationInvalid

            uri == "${appScheme}://${authContext}/verification-error" -> DeepLink.VerificationError

            uri.startsWith("${appScheme}://${authContext}reset-password") -> {
                val token = extractTokenFromUri(uri)
                token?.let { DeepLink.ResetPassword(token) }
            }

            else -> null
        }
    }

    fun extractTokenFromUri(uri: String): String? {
        val token = uri.substringAfter(delimiter = "token", missingDelimiterValue = "")
        return token.ifEmpty { null }
    }
}

const val appScheme = "catsapp"
const val authContext = "auth"