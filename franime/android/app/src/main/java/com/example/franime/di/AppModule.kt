package com.example.franime.di

import com.example.franime.data.remote.FrAnimeApi
import com.example.franime.data.repository.AnimeRepositoryImpl
import com.example.franime.domain.repository.AnimeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideApi(): FrAnimeApi = Retrofit.Builder()
        .baseUrl("http://10.0.2.2:8000/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(FrAnimeApi::class.java)

    @Provides
    @Singleton
    fun provideRepository(api: FrAnimeApi): AnimeRepository = AnimeRepositoryImpl(api)
}
