package com.fausto.deeplink

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object CatalogKey : NavKey

@Serializable
data class DetailsKey(val breedId: String, val referenceImageId: String) : NavKey

@Serializable
data object AccountKey : NavKey

@Serializable
data object ForgotPasswordKey : NavKey

val LOGIN_DEEP_LINK_URL =
    "catsapp://auth/login" + "?${LoginKey::accountVerified.name}={${LoginKey::accountVerified.name}}"

@Serializable
data class LoginKey(val accountVerified: Boolean = false) : NavDeepLinkRecipeKey {
    override val parent: NavKey = CatalogKey
    override val deeplinkUrl: String = LOGIN_DEEP_LINK_URL
    override val name: String = "login"
}

@Serializable
data object RegisterKey : NavKey

val RESET_PASSWORD_DEEP_LINK_URL =
    "catsapp://auth/reset-password" + "?${ResetPasswordKey::token.name}={${ResetPasswordKey::token.name}}"

@Serializable
data class ResetPasswordKey(val token: String) : NavDeepLinkRecipeKey {
    override val name: String = "reset-password"
    override val parent: NavKey = LoginKey()
    override val deeplinkUrl: String = RESET_PASSWORD_DEEP_LINK_URL
}

@Serializable
data class EditAccountKey(val userEmail: String) : NavKey

@Serializable
data class ChangeEmailKey(val userEmail: String) : NavKey