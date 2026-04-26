package com.fausto.cats.deeplink

sealed class DeepLink {

    data class VerificationSuccess(val token: String) : DeepLink()
    data object VerificationExpired : DeepLink()
    data object VerificationInvalid : DeepLink()
    data object VerificationError : DeepLink()
    data class ResetPassword(val token: String) : DeepLink()
}