package com.fausto.details.domain.di

import com.fausto.details.domain.usecase.GetBreedByIdUseCase
import com.fausto.details.domain.usecase.GetBreedByIdUseCaseImpl
import com.fausto.details.domain.usecase.GetImagesByIdUseCase
import com.fausto.details.domain.usecase.GetImagesByIdUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class UseCaseModule {

    @Binds
    abstract fun bindsGetBreedByIdUseCase(getBreedsUseCaseImpl: GetBreedByIdUseCaseImpl): GetBreedByIdUseCase

    @Binds
    abstract fun bindsGetImagesByIdUseCase(getImagesByIdUseCaseImpl: GetImagesByIdUseCaseImpl): GetImagesByIdUseCase
}