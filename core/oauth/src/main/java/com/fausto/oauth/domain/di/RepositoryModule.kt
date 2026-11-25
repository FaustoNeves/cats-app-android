package com.fausto.oauth.domain.di

import com.fausto.oauth.data.repository.AuthorizationRepositoryImpl
import com.fausto.oauth.data.repository.TokenExchangeRepositoryImpl
import com.fausto.oauth.domain.repository.AuthorizationRepository
import com.fausto.oauth.domain.repository.TokenExchangeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    fun bindsAuthorizationRepository(authorizationRepositoryImpl: AuthorizationRepositoryImpl): AuthorizationRepository

    @Binds
    fun bindsTokenExchangeRepository(tokenExchangeRepositoryImpl: TokenExchangeRepositoryImpl): TokenExchangeRepository
}