package com.jlbit.dragonballwiki.domain.model

import com.google.gson.annotations.SerializedName

data class PageResponse<T>(
    @SerializedName("items") val items: List<T>,
    @SerializedName("meta") val meta: Meta?,
    @SerializedName("links") val links: Links?,
)