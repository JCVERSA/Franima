package com.jcversa.franimay.di

import android.content.Context
import androidx.room.Room
import com.jcversa.franimay.data.local.AppDatabase
import com.jcversa.franimay.data.local.DownloadDao
import com.jcversa.franimay.data.remote.FrAnimeApi
import com.jcversa.franimay.data.repository.AnimeRepositoryImpl
import com.jcversa.franimay.data.repository.DownloadRepositoryImpl
import com.jcversa.franimay.domain.repository.AnimeRepository
import com.jcversa.franimay.domain.repository.DownloadRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://10.0.2.2:8000/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApi(retrofit: Retrofit): FrAnimeApi = retrofit.create(FrAnimeApi::class.java)

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(context, AppDatabase::class.java, "franime.db").build()
    }

    @Provides
    fun provideDownloadDao(db: AppDatabase): DownloadDao = db.downloadDao()

    @Provides
    @Singleton
    fun provideAnimeRepository(api: FrAnimeApi): AnimeRepository = AnimeRepositoryImpl(api)

    @Provides
    @Singleton
    fun provideDownloadRepository(dao: DownloadDao): DownloadRepository = DownloadRepositoryImpl(dao)
}
