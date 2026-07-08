package com.fausto.authentication.domain.di

import com.fausto.authentication.domain.usecase.DeleteUserProfileUseCase
import com.fausto.authentication.domain.usecase.DeleteUserProfileUseCaseImpl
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
import com.fausto.authentication.domain.usecase.UpdateCredentialsUseCase
import com.fausto.authentication.domain.usecase.UpdateCredentialsUseCaseImpl
import com.fausto.authentication.domain.usecase.UpdateUserProfileUseCase
import com.fausto.authentication.domain.usecase.UpdateUserProfileUseCaseImpl
import com.fausto.authentication.domain.usecase.UserProfileUseCase
import com.fausto.authentication.domain.usecase.UserProfileUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
interface UseCaseModule {

    @Binds
    fun bindsRegisterUseCase(registerUseCaseImpl: RegisterUseCaseImpl): RegisterUseCase

    @Binds
    fun bindsLoginUseCase(loginUseCaseImpl: LoginUseCaseImpl): LoginUseCase

    @Binds
    fun bindsResendVerificationUseCase(resendVerificationUseCaseImpl: ResendVerificationUseCaseImpl): ResendVerificationUseCase

    @Binds
    fun bindsForgotPasswordUseCase(forgotPasswordUseCaseImpl: ForgotPasswordUseCaseImpl): ForgotPasswordUseCase

    @Binds
    fun bindsResetPasswordUseCase(resetPasswordUseCaseImpl: ResetPasswordUseCaseImpl): ResetPasswordUseCase

    @Binds
    fun bindsUpdateCredentialsUseCase(updateCredentialsUseCaseImpl: UpdateCredentialsUseCaseImpl): UpdateCredentialsUseCase

    @Binds
    fun bindsUserProfileUseCase(userProfileUseCaseImpl: UserProfileUseCaseImpl): UserProfileUseCase

    @Binds
    fun bindsUpdateUserProfileUseCase(updateUserProfileUseCaseImpl: UpdateUserProfileUseCaseImpl): UpdateUserProfileUseCase

    @Binds
    fun bindsDeleteUserProfileUseCase(deleteUserProfileUseCaseImpl: DeleteUserProfileUseCaseImpl): DeleteUserProfileUseCase
}