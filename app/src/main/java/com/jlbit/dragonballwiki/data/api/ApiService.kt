package com.jlbit.dragonballwiki.data.api

import com.jlbit.dragonballwiki.data.entity.CharacterEntity
import com.jlbit.dragonballwiki.data.entity.PageResponseEntity
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("characters")
    suspend fun getCharactersApi(): PageResponseEntity<CharacterEntity>

    @GET("characters/{id}")
    suspend fun getCharacterApi(@Path("id") id: String): CharacterEntity

}