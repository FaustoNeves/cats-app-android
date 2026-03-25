package com.fausto.authentication.data.di

import com.fausto.authentication.data.service.AuthenticationService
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
    fun providesAuthenticationService(retrofitInstance: Retrofit): AuthenticationService {
        return retrofitInstance.create(AuthenticationService::class.java)
    }
}