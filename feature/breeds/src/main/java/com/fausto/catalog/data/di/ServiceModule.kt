package com.fausto.catalog.data.di

import com.fausto.catalog.data.service.CatalogService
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
    fun providesBreedsService(retrofitInstance: Retrofit): CatalogService {
        return retrofitInstance.create(CatalogService::class.java)
    }
}