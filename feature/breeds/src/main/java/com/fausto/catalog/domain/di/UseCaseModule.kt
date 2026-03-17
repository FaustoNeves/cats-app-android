package com.fausto.catalog.domain.di

import com.fausto.catalog.domain.usecase.GetBreedsUseCase
import com.fausto.catalog.domain.usecase.GetBreedsUseCaseImpl
import com.fausto.catalog.domain.usecase.GetBreedsBySearchUseCase
import com.fausto.catalog.domain.usecase.GetBreedsBySearchUseCaseImpl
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
    abstract fun bindGetBreedsBySearchUseCase(useCaseImpl: GetBreedsBySearchUseCaseImpl): GetBreedsBySearchUseCase
}