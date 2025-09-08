package com.jlbit.dragonballwiki.domain.usecase

import com.jlbit.dragonballwiki.data.repository.CharacterRepositoryImpl
import com.jlbit.dragonballwiki.domain.model.Character
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(private val characterRepositoryImpl : CharacterRepositoryImpl) {

    suspend fun getCharacters(): List<Character>? {
        return characterRepositoryImpl.getCharacters()
    }

}