package com.fausto.data.di

import com.fausto.data.service.CatsService
import com.fausto.data.service.CatsServiceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class ServiceModule {

    @Binds
    abstract fun bindCatsService(catsService: CatsServiceImpl): CatsService
}