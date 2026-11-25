package com.fausto.deeplink

import android.net.Uri

enum class DeepLinkMatcher(val type: String) {
    INVALID_DEEP_LINK_SEGMENT("invalid-link"), AUTHORIZATION_CODE_FLOW_DEEP_LINK_SEGMENT("oauth2redirect")
}

fun matchDeepLink(deepLinkUri: Uri): DeepLinkMatcher {
    return if (deepLinkUri.pathSegments.contains(DeepLinkMatcher.AUTHORIZATION_CODE_FLOW_DEEP_LINK_SEGMENT.type)) {
        DeepLinkMatcher.AUTHORIZATION_CODE_FLOW_DEEP_LINK_SEGMENT
    } else {
        DeepLinkMatcher.INVALID_DEEP_LINK_SEGMENT
    }
}