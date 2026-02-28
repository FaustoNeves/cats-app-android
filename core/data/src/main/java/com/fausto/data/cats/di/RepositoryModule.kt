package com.fausto.data.cats.di

import com.fausto.data.cats.repository.CatsRepository
import com.fausto.data.cats.repository.CatsRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindCatsRepository(catsRepository: CatsRepositoryImpl): CatsRepository
}