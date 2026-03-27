package com.fausto.cats.deeplink

sealed class DeepLink {

    data object VerificationSuccess : DeepLink()
    data object VerificationExpired : DeepLink()
    data object VerificationInvalid : DeepLink()
    data object VerificationError : DeepLink()
    data class ResetPassword(val token: String) : DeepLink()
}