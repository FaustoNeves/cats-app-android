package com.fausto.deeplink

import android.net.Uri

const val OAUTH_URI_PATH = "/oauth2redirect/catsapi"

fun isOAuthDeepLink(deepLink: Uri): Boolean {
    return deepLink.pathSegments.contains(OAUTH_URI_PATH)
}