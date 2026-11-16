package com.fausto.oauth.domain.di

import com.fausto.oauth.domain.usecase.AuthorizationCodeFlowUseCase
import com.fausto.oauth.domain.usecase.AuthorizationCodeFlowUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface UseCaseModule {

    @Binds
    fun bindsAuthorizationCodeFlowUseCase(authorizationCodeFlowUseCaseImpl: AuthorizationCodeFlowUseCaseImpl): AuthorizationCodeFlowUseCase
}