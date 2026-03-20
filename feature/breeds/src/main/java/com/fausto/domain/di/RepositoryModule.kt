package com.fausto.domain.di

import com.fausto.data.repository.BreedsRepositoryImpl
import com.fausto.domain.repository.BreedsRepository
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