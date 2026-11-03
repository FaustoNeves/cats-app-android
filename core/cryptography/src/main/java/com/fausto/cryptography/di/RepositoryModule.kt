package com.fausto.cryptography.di

import com.fausto.cryptography.repository.EncryptionManagerRepository
import com.fausto.cryptography.repository.EncryptionManagerRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindsEncryptionManagerRepository(encryptionManagerRepositoryImpl: EncryptionManagerRepositoryImpl): EncryptionManagerRepository
}