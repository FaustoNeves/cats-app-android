package com.fausto.oauth.data.repository

import com.fausto.datastore.repository.DataStorePreferencesRepository
import com.fausto.oauth.domain.model.PkceModel
import com.fausto.oauth.domain.repository.PkceRepository
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64
import javax.inject.Inject

const val PKCE_VERIFIER = "PKCE_VERIFIER"
const val PKCE_STATE = "PKCE_STATE"

class PkceRepositoryImpl @Inject constructor(private val dataStorePreferencesRepository: DataStorePreferencesRepository) :
    PkceRepository {

    private val random = SecureRandom()
    private val encoder = Base64.getUrlEncoder().withoutPadding()

    override suspend fun createPkce(): PkceModel {
        val verifier = randomUrlSafe(32)
        val challenge = challengeFor(verifier)
        val state = randomUrlSafe(16)
        dataStorePreferencesRepository.saveStringValue(keyName = PKCE_VERIFIER, value = verifier)
        dataStorePreferencesRepository.saveStringValue(keyName = PKCE_STATE, value = state)
        return PkceModel(verifier = verifier, challenge = challenge, state = state)
    }

    private fun challengeFor(verifier: String): String {
        val hash =
            MessageDigest.getInstance("SHA-256").digest(verifier.toByteArray(Charsets.US_ASCII))
        return encoder.encodeToString(hash)
    }

    private fun randomUrlSafe(byteCount: Int): String =
        encoder.encodeToString(ByteArray(byteCount).also { random.nextBytes(it) })
}
