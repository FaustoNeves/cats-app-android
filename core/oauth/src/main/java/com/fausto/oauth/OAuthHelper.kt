package com.fausto.oauth

import okhttp3.HttpUrl.Companion.toHttpUrl
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64
import javax.inject.Inject
import com.fausto.datastore.repository.DataStorePreferencesRepository
import com.fausto.oauth.OAuthConfig.PKCE_STATE
import com.fausto.oauth.OAuthConfig.PKCE_VERIFIER

data class PkceChallenge(val verifier: String, val challenge: String, val state: String)

object OAuthConfig {
    const val CLIENT_ID = "cats-app-android"
    const val REDIRECT_URI = "com.fausto.cats:/oauth2redirect/catsapi"
    const val SCOPE = "cats.read"

    const val PKCE_VERIFIER = "PKCE_VERIFIER"
    const val PKCE_STATE = "PKCE_STATE"
}

class Pkce @Inject constructor(private val dataStorePreferencesRepository: DataStorePreferencesRepository) {

    private val random = SecureRandom()
    private val encoder = Base64.getUrlEncoder().withoutPadding()

    suspend fun create(): PkceChallenge {
        val verifier = randomUrlSafe(32)
        val challenge = challengeFor(verifier)
        val state = randomUrlSafe(16)
        dataStorePreferencesRepository.saveStringValue(keyName = PKCE_VERIFIER, value = verifier)
        dataStorePreferencesRepository.saveStringValue(keyName = PKCE_STATE, value = state)
        return PkceChallenge(verifier = verifier, challenge = challenge, state = state)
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