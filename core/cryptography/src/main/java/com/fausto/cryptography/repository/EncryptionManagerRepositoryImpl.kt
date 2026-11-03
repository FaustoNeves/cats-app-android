package com.fausto.cryptography.repository

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.spec.GCMParameterSpec
import javax.inject.Inject

class EncryptionManagerRepositoryImpl @Inject constructor() : EncryptionManagerRepository {
    val transformationName = "AES/GCM/NoPadding"
    val androidKeyStore = "AndroidKeyStore"
    private val keyAlias = "cats_token_key"
    private val keyStore = KeyStore.getInstance(androidKeyStore).apply { load(null) }

    init {
        createKeyIfNeeded()
    }

    private fun createKeyIfNeeded() {
        if (keyStore.containsAlias(keyAlias)) return
        val keyGenerator = KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES, androidKeyStore
        )
        keyGenerator.init(
            KeyGenParameterSpec.Builder(
                keyAlias, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
            ).setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).build()
        )
        keyGenerator.generateKey()
    }

    override fun encrypt(accessToken: String): String {
        val cipher = Cipher.getInstance(transformationName)
        cipher.init(Cipher.ENCRYPT_MODE, keyStore.getKey(keyAlias, null))
        val iv = cipher.iv
        val encrypted = cipher.doFinal(accessToken.toByteArray())
        return Base64.encodeToString(iv + encrypted, Base64.DEFAULT)
    }

    override fun decrypt(encryptedAccessToken: String): String {
        val decoded = Base64.decode(encryptedAccessToken, Base64.DEFAULT)
        val iv = decoded.copyOfRange(0, 12)
        val encrypted = decoded.copyOfRange(12, decoded.size)
        val cipher = Cipher.getInstance(transformationName)
        cipher.init(Cipher.DECRYPT_MODE, keyStore.getKey(keyAlias, null), GCMParameterSpec(128, iv))
        return String(cipher.doFinal(encrypted))
    }
}