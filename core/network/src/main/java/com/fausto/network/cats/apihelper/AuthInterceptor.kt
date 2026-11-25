package com.fausto.network.cats.apihelper

import com.fausto.persistence.repository.TokenRepository
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenRepository: TokenRepository
) : Interceptor {

    override fun intercept(
        chain: Interceptor.Chain
    ): Response {

        val token = tokenRepository.accessToken()

        val request =
            chain.request()
                .newBuilder()
                .apply {
                    if (!token.isNullOrBlank()) {
                        addHeader(
                            "Authorization",
                            "Bearer $token"
                        )
                    }
                }
                .build()

        return chain.proceed(request)
    }
}