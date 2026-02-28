package com.fausto.data.cats.di

import com.fausto.data.BuildConfig
import com.fausto.data.cats.rest.CatsService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit

@Module
@InstallIn(ViewModelComponent::class)
internal object CatsServiceModule {

    @Provides
    fun provideCatsService(): CatsService {
        val json = Json { ignoreUnknownKeys = true }
        val contentType = "application/json".toMediaType()
        return Retrofit.Builder().baseUrl(BuildConfig.BASE_URL).client(
            OkHttpClient.Builder()
                .build()
        ).addConverterFactory(json.asConverterFactory(contentType)).build()
            .create(CatsService::class.java)
    }
}