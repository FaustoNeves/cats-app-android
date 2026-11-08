package com.fausto.oauth

import okhttp3.HttpUrl.Companion.toHttpUrl
import com.fausto.oauth.domain.model.PkceModel

object OAuthConfig {
    const val CLIENT_ID = "cats-app-android"
    const val REDIRECT_URI = "com.fausto.cats:/oauth2redirect/catsapi"
    const val SCOPE = "cats.read"
}

fun buildAuthorizeUrl(baseUrl: String, pkce: PkceModel): String =
    baseUrl.toHttpUrl().newBuilder().addPathSegments("oauth2/authorize")
        .addQueryParameter("response_type", "code")
        .addQueryParameter("client_id", OAuthConfig.CLIENT_ID)
        .addQueryParameter("redirect_uri", OAuthConfig.REDIRECT_URI)
        .addQueryParameter("scope", OAuthConfig.SCOPE).addQueryParameter("state", pkce.state)
        .addQueryParameter("code_challenge", pkce.challenge)
        .addQueryParameter("code_challenge_method", "S256").build().toString()