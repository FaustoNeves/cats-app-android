package com.fausto.deeplink

val LOGIN_DEEP_LINK_URL =
    "catsapp://auth/login" + "?${LoginKey::accountVerified.name}={${LoginKey::accountVerified.name}}"

val RESET_PASSWORD_DEEP_LINK_URL =
    "catsapp://auth/reset-password" + "?${ResetPasswordKey::token.name}={${ResetPasswordKey::token.name}}"

val EMAIL_CHANGE_SUCCESS_URL = "catsapp://auth/email-change-success"