package com.fausto.datastore.di

import com.fausto.datastore.repository.DataStorePreferencesRepository
import com.fausto.datastore.repository.DataStorePreferencesRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DataStorePreferencesRepositoryModule {

    @Binds
    abstract fun bindsDataStorePreferencesRepository(dataStoreRepositoryImpl: DataStorePreferencesRepositoryImpl): DataStorePreferencesRepository
}