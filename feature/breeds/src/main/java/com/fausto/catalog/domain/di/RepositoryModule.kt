package com.fausto.catalog.domain.di

import com.fausto.catalog.data.repository.BreedsRepositoryImpl
import com.fausto.catalog.domain.repository.BreedsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindsBreedsRepository(breedsRepositoryImpl: BreedsRepositoryImpl): BreedsRepository
}