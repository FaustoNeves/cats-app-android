package com.fausto.oauth

import okhttp3.HttpUrl.Companion.toHttpUrl
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64

data class PkceChallenge(val verifier: String, val challenge: String, val state: String)

object OAuthConfig {
    const val CLIENT_ID = "cats-app-android"
    const val REDIRECT_URI = "com.fausto.cats:/oauth2redirect/catsapi"
    const val SCOPE = "cats.read"
}

object Pkce {
    private val random = SecureRandom()
    private val encoder = Base64.getUrlEncoder().withoutPadding()

    fun create(): PkceChallenge {
        val verifier = randomUrlSafe(32)
        return PkceChallenge(verifier, challengeFor(verifier), randomUrlSafe(16))
    }

    private fun challengeFor(verifier: String): String {
        val hash =
            MessageDigest.getInstance("SHA-256").digest(verifier.toByteArray(Charsets.US_ASCII))
        return encoder.encodeToString(hash)
    }

    private fun randomUrlSafe(byteCount: Int): String =
        encoder.encodeToString(ByteArray(byteCount).also { random.nextBytes(it) })
}

fun buildAuthorizeUrl(baseUrl: String, pkce: PkceChallenge): String =
    baseUrl.toHttpUrl().newBuilder().addPathSegments("oauth2/authorize")
        .addQueryParameter("response_type", "code")
        .addQueryParameter("client_id", OAuthConfig.CLIENT_ID)
        .addQueryParameter("redirect_uri", OAuthConfig.REDIRECT_URI)
        .addQueryParameter("scope", OAuthConfig.SCOPE).addQueryParameter("state", pkce.state)
        .addQueryParameter("code_challenge", pkce.challenge)
        .addQueryParameter("code_challenge_method", "S256").build().toString()