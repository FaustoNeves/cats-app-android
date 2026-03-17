package com.fausto.details.data.di

import com.fausto.details.data.service.DetailsService
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {

    fun providesDetailsService(retrofitInstance: Retrofit): DetailsService {
        return retrofitInstance.create(DetailsService::class.java)
    }
}