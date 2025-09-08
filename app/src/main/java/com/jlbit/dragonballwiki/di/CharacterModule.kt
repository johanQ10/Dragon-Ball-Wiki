package com.jlbit.dragonballwiki.di

import com.jlbit.dragonballwiki.data.repository.CharacterRepositoryImpl
import com.jlbit.dragonballwiki.domain.usecase.GetCharacterUseCase
import com.jlbit.dragonballwiki.domain.usecase.GetCharactersUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class CharacterModule {

    @Provides
    @Singleton
    fun charactersUseCaseProvider(repositoryImpl: CharacterRepositoryImpl): GetCharactersUseCase {
        return GetCharactersUseCase(repositoryImpl)
    }

    @Provides
    @Singleton
    fun characterUseCaseProvider(repositoryImpl: CharacterRepositoryImpl): GetCharacterUseCase {
        return GetCharacterUseCase(repositoryImpl)
    }

}