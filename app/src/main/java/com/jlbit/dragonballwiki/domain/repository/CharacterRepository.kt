package com.jlbit.dragonballwiki.domain.repository

import com.jlbit.dragonballwiki.domain.model.Character

interface CharacterRepository {
    suspend fun getCharacters(): List<Character>

    suspend fun getCharacter(id : String) : Character
}