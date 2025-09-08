package com.jlbit.dragonballwiki.data.entity

import com.google.gson.annotations.SerializedName

data class LinksEntity(
    @SerializedName("first") val first: String?,
    @SerializedName("previous") val previous: String?,
    @SerializedName("next") val next: String?,
    @SerializedName("last") val last: String?,
)