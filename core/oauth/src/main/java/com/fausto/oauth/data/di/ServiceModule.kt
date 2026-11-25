package com.fausto.oauth.data.di

import com.fausto.network.BuildConfig.AUTHORIZATION_SERVER_BASE_URL
import com.fausto.oauth.data.service.OAuthService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {

    @Singleton
    @Provides
    fun providesOAuthService(
        retrofitInstance: Retrofit, client: OkHttpClient, json: Json
    ): OAuthService {
        val contentType = "application/json".toMediaType()
        val oAuthRetrofitInstance =
            retrofitInstance.newBuilder().baseUrl(AUTHORIZATION_SERVER_BASE_URL).client(client)
                .addConverterFactory(json.asConverterFactory(contentType)).build()
        return oAuthRetrofitInstance.create(OAuthService::class.java)
    }
}