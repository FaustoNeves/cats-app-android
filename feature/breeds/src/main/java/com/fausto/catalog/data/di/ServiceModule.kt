package com.fausto.catalog.data.di

import com.fausto.catalog.data.service.CatalogService
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {

    fun providesBreedsService(retrofitInstance: Retrofit): CatalogService {
        return retrofitInstance.create(CatalogService::class.java)
    }
}