package com.jlbit.dragonballwiki.domain.model

import com.google.gson.annotations.SerializedName

data class Planet(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String?,
    @SerializedName("image") val image: String?,
    @SerializedName("isDestroyed") val isDestroyed: Boolean? = false,
    @SerializedName("description") val description: String?,
    @SerializedName("characters") val characters: List<Character>?
)