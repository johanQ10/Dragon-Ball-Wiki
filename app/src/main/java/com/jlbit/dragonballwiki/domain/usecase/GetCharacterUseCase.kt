package com.jlbit.dragonballwiki.domain.usecase

import com.jlbit.dragonballwiki.data.repository.CharacterRepositoryImpl
import com.jlbit.dragonballwiki.domain.model.Character
import javax.inject.Inject

class GetCharacterUseCase @Inject constructor(private val characterRepositoryImpl : CharacterRepositoryImpl) {

    suspend fun getCharacter(id: String): Character? {
        return characterRepositoryImpl.getCharacter(id)
    }

}