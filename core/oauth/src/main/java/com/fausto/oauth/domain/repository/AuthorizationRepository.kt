package com.fausto.oauth.domain.repository

import com.fausto.common.result.ResultWrapper

fun interface AuthorizationRepository {
    suspend fun buildAuthorizeUrl(baseUrl: String): ResultWrapper<String>
}