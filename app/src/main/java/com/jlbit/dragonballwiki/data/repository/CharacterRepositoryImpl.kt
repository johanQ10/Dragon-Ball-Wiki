package com.jlbit.dragonballwiki.data.repository

import com.jlbit.dragonballwiki.data.api.ApiService
import com.jlbit.dragonballwiki.data.toCharacter
import com.jlbit.dragonballwiki.domain.model.Character
import com.jlbit.dragonballwiki.domain.repository.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(private val apiService: ApiService): CharacterRepository {

    override suspend fun getCharacters(): List<Character> {
        return apiService.getCharactersApi().items.map { it.toCharacter() }
    }

    override suspend fun getCharacter(id: String): Character {
        return apiService.getCharacterApi(id).toCharacter()
    }

}