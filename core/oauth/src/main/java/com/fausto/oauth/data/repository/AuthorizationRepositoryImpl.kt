package com.fausto.oauth.data.repository

import com.fausto.common.result.ResultWrapper
import com.fausto.datastore.repository.DataStorePreferencesRepository
import com.fausto.oauth.data.helper.BUILD_AUTHORIZATION_URL_ERROR_CODE
import com.fausto.oauth.domain.repository.AuthorizationRepository
import okhttp3.HttpUrl.Companion.toHttpUrl
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64
import javax.inject.Inject

const val CLIENT_ID = "cats-app-android"
const val REDIRECT_URI = "com.fausto.cats:/oauth2redirect/catsapi"
const val SCOPE = "cats.read"
const val PKCE_VERIFIER = "PKCE_VERIFIER"
const val PKCE_STATE = "PKCE_STATE"

class AuthorizationRepositoryImpl @Inject constructor(private val dataStorePreferencesRepository: DataStorePreferencesRepository) :
    AuthorizationRepository {

    private val random = SecureRandom()
    private val encoder = Base64.getUrlEncoder().withoutPadding()

    private fun challengeFor(verifier: String): String {
        val hash =
            MessageDigest.getInstance("SHA-256").digest(verifier.toByteArray(Charsets.US_ASCII))
        return encoder.encodeToString(hash)
    }

    private fun randomUrlSafe(byteCount: Int): String =
        encoder.encodeToString(ByteArray(byteCount).also { random.nextBytes(it) })

    override suspend fun buildAuthorizeUrl(
        baseUrl: String
    ): ResultWrapper<String> {
        runCatching {
            val verifier = randomUrlSafe(32)
            val challenge = challengeFor(verifier)
            val state = randomUrlSafe(16)
            dataStorePreferencesRepository.saveStringValue(
                keyName = PKCE_VERIFIER, value = verifier
            )
            dataStorePreferencesRepository.saveStringValue(keyName = PKCE_STATE, value = state)
            baseUrl.toHttpUrl().newBuilder().addPathSegments("oauth2/authorize")
                .addQueryParameter("response_type", "code")
                .addQueryParameter("client_id", CLIENT_ID)
                .addQueryParameter("redirect_uri", REDIRECT_URI).addQueryParameter("scope", SCOPE)
                .addQueryParameter("state", state).addQueryParameter("code_challenge", challenge)
                .addQueryParameter("code_challenge_method", "S256").build().toString()
        }.fold(onSuccess = { authorizationUrl ->
            return ResultWrapper.Success(authorizationUrl)
        }, onFailure = {
            return ResultWrapper.Error(code = BUILD_AUTHORIZATION_URL_ERROR_CODE)
        })
    }
}
