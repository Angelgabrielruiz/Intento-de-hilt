package com.alilopez.demo.features.rickandmorty.data.di

import com.alilopez.demo.core.network.RickAndMortyApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RickandMortyNetworkModule {

    @Provides
    @Singleton
    fun provideRickAndMortyApi(
        @RickAndMortyRetrofit retrofit: Retrofit
    ): RickAndMortyApi {
        return retrofit.create(RickAndMortyApi::class.java)
    }
}