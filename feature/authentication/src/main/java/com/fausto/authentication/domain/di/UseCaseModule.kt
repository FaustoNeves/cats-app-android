package com.fausto.authentication.domain.di

import com.fausto.authentication.domain.usecase.ForgotPasswordUseCase
import com.fausto.authentication.domain.usecase.ForgotPasswordUseCaseImpl
import com.fausto.authentication.domain.usecase.LoginUseCase
import com.fausto.authentication.domain.usecase.LoginUseCaseImpl
import com.fausto.authentication.domain.usecase.RegisterUseCase
import com.fausto.authentication.domain.usecase.RegisterUseCaseImpl
import com.fausto.authentication.domain.usecase.ResendVerificationUseCase
import com.fausto.authentication.domain.usecase.ResendVerificationUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface UseCaseModule {

    @Binds
    fun bindsRegisterUseCase(registerUseCaseImpl: RegisterUseCaseImpl): RegisterUseCase

    @Binds
    fun bindsLoginUseCase(loginUseCaseImpl: LoginUseCaseImpl): LoginUseCase

    @Binds
    fun bindsResendVerificationUseCase(resendVerificationUseCaseImpl: ResendVerificationUseCaseImpl): ResendVerificationUseCase

    @Binds
    fun bindsForgotPassword(forgotPasswordUseCaseImpl: ForgotPasswordUseCaseImpl): ForgotPasswordUseCase
}