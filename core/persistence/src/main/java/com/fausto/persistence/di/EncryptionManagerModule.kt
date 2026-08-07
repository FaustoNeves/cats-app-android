package com.fausto.persistence.di

import com.fausto.persistence.cryptography.EncryptionManager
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
    fun providesEncryptionManager(): EncryptionManager = EncryptionManager()
}
