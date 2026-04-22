package com.fausto.authentication.domain.di

import com.fausto.authentication.domain.usecase.ForgotPasswordUseCase
import com.fausto.authentication.domain.usecase.ForgotPasswordUseCaseImpl
import com.fausto.authentication.domain.usecase.LoginUseCase
import com.fausto.authentication.domain.usecase.LoginUseCaseImpl
import com.fausto.authentication.domain.usecase.RegisterUseCase
import com.fausto.authentication.domain.usecase.RegisterUseCaseImpl
import com.fausto.authentication.domain.usecase.ResendVerificationUseCase
import com.fausto.authentication.domain.usecase.ResendVerificationUseCaseImpl
import com.fausto.authentication.domain.usecase.ResetPasswordUseCase
import com.fausto.authentication.domain.usecase.ResetPasswordUseCaseImpl
import com.fausto.persistence.repository.TokenRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class UseCaseModule {

    @Binds
    abstract fun bindsForgotPasswordUseCase(forgotPasswordUseCaseImpl: ForgotPasswordUseCaseImpl): ForgotPasswordUseCase

    @Binds
    abstract fun bindsLoginUseCase(loginUseCaseImpl: LoginUseCaseImpl): LoginUseCase

    @Binds
    abstract fun bindsRegisterUseCase(registerUseCaseImpl: RegisterUseCaseImpl): RegisterUseCase

    @Binds
    abstract fun bindsResendVerificationUseCase(resendVerificationUseCaseImpl: ResendVerificationUseCaseImpl): ResendVerificationUseCase

    @Binds
    abstract fun bindsResetPasswordUseCase(resetPasswordUseCaseImpl: ResetPasswordUseCaseImpl): ResetPasswordUseCase
}