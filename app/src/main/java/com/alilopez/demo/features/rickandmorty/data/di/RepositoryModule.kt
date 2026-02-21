package com.alilopez.demo.features.rickandmorty.data.di

@Module
@InstallIn(SingletonComponent::class)
abstract class CharactersRepositoryModule {
    @Binds
    abstract fun bindCharactersRepository(
        impl: CharactersRepositoryImpl
    ): CharactersRepository
}