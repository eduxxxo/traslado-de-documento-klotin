package com.example.doctraslado.di

import com.example.doctranslado.data.remote.TranslationApi
import com.example.doctranslado.data.repository.TranslationRepositoryImpl
import com.example.doctranslado.domain.repository.TranslationRepository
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
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://libretranslate.de/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApi(retrofit: Retrofit): TranslationApi {
        return retrofit.create(TranslationApi::class.java)
    }

    @Provides
    @Singleton
    fun provideRepository(api: TranslationApi): TranslationRepository {
        return TranslationRepositoryImpl(api)
    }
}
