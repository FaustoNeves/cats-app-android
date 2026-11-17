package com.fausto.oauth.data.di

import com.fausto.oauth.data.service.OAuthService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {

    @Singleton
    @Provides
    fun providesOAuthService(retrofitInstance: Retrofit): OAuthService {
        return retrofitInstance.create(OAuthService::class.java)
    }
}