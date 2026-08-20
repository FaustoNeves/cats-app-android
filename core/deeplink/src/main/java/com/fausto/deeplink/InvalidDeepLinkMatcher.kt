package com.fausto.deeplink

import android.net.Uri

const val INVALID_DEEP_LINK_SEGMENT = "invalid-link"

fun isInvalidDeepLink(deepLinkUri: Uri): Boolean {
    return deepLinkUri.pathSegments.contains(INVALID_DEEP_LINK_SEGMENT)
}