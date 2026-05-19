package com.fausto.domain.di

import com.fausto.domain.usecase.GetBreedDetailsUseCase
import com.fausto.domain.usecase.GetBreedDetailsUseCaseImpl
import com.fausto.domain.usecase.GetBreedsBySearchUseCase
import com.fausto.domain.usecase.GetBreedsBySearchUseCaseImpl
import com.fausto.domain.usecase.GetBreedsUseCase
import com.fausto.domain.usecase.GetBreedsUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class UseCaseModule {

    @Binds
    abstract fun bindsGetBreedsUseCase(useCase: GetBreedsUseCaseImpl): GetBreedsUseCase

    @Binds
    abstract fun bindsGetBreedsBySearchUseCase(useCaseImpl: GetBreedsBySearchUseCaseImpl): GetBreedsBySearchUseCase

    @Binds
    abstract fun bindsGetBreedDetailsUseCase(getBreedDetailsUseCaseImpl: GetBreedDetailsUseCaseImpl): GetBreedDetailsUseCase
}