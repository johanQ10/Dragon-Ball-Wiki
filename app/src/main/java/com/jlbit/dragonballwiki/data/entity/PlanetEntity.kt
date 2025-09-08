package com.jlbit.dragonballwiki.data.entity

import com.google.gson.annotations.SerializedName

data class PlanetEntity(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String?,
    @SerializedName("image") val image: String?,
    @SerializedName("isDestroyed") val isDestroyed: Boolean? = false,
    @SerializedName("description") val description: String?,
    @SerializedName("characters") val characterEntities: List<CharacterEntity>?
)