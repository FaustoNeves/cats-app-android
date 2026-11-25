package com.fausto.oauth.domain.di

import com.fausto.oauth.domain.usecase.AuthorizationCodeUseCase
import com.fausto.oauth.domain.usecase.AuthorizationCodeUseCaseImpl
import com.fausto.oauth.domain.usecase.TokenExchangeUseCase
import com.fausto.oauth.domain.usecase.TokenExchangeUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface UseCaseModule {

    @Binds
    fun bindsAuthorizationCodeUseCase(authorizationCodeFlowUseCaseImpl: AuthorizationCodeUseCaseImpl): AuthorizationCodeUseCase

    @Binds
    fun bindsTokenExchangeUseCase(tokenExchangeUseCaseImpl: TokenExchangeUseCaseImpl): TokenExchangeUseCase
}