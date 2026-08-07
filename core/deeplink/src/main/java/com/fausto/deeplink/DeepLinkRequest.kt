package com.fausto.deeplink

import android.net.Uri

/**
 * Parse the requested Uri and store it in an easily readable format
 *
 * @param uri the target deeplink uri to link to
 */
class DeepLinkRequest(
    val uri: Uri
) {
    /**
     * A list of path segments
     */
    val pathSegments: List<String> = uri.pathSegments

    /**
     * A map of query name to query value
     */
    val queries = buildMap {
        uri.queryParameterNames.forEach { argName ->
            this[argName] = uri.getQueryParameter(argName)!!
        }
    }
}