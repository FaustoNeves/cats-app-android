package com.fausto.cryptography.repository

interface EncryptionManagerRepository {

    fun encrypt(accessToken: String): String
    fun decrypt(encryptedAccessToken: String): String
}