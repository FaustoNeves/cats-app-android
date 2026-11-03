package com.fausto.cryptography.di

import com.fausto.cryptography.repository.EncryptionManagerRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class EncryptionManagerModule {
    @Provides
    @Singleton
    fun providesEncryptionManager(): EncryptionManagerRepositoryImpl = EncryptionManagerRepositoryImpl()
}