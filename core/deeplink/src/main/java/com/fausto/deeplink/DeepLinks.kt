package com.fausto.deeplink

val LOGIN_DEEP_LINK_URL =
    "catsapp://auth/login" + "?${LoginKey::accountVerified.name}={${LoginKey::accountVerified.name}}"

fun AUTHORIZATION_CODE_DEEP_LINK_URL(uri: String) =
    "catsapp://auth/login" + "?${LoginKey::authorizationCodeUri.name}=$uri"

val RESET_PASSWORD_DEEP_LINK_URL =
    "catsapp://auth/reset-password" + "?${ResetPasswordKey::token.name}={${ResetPasswordKey::token.name}}"

fun EMAIL_CHANGE_SUCCESS_URL(isAuthenticated: Boolean): String {
    return if (isAuthenticated) "catsapp://auth/email-change-success" + "?${AccountKey::emailChangeSuccess.name}={${AccountKey::emailChangeSuccess.name}}"
    else "catsapp://auth/email-change-success" + "?${LoginKey::emailChangeSuccess.name}={${AccountKey::emailChangeSuccess.name}}"
}