package com.jlbit.dragonballwiki.data.entity

import com.google.gson.annotations.SerializedName

data class TransformationEntity(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String?,
    @SerializedName("image") val image: String?,
    @SerializedName("ki") val ki: String?,
)