package com.fausto.data.di

import com.fausto.data.service.BreedsService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {

    @Provides
    @Singleton
    fun providesBreedsService(retrofitInstance: Retrofit): BreedsService {
        return retrofitInstance.create(BreedsService::class.java)
    }
}