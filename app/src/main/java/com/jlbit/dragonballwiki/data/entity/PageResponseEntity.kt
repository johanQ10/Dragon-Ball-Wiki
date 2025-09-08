package com.jlbit.dragonballwiki.data.entity

import com.google.gson.annotations.SerializedName

data class PageResponseEntity<T>(
    @SerializedName("items") val items: List<T>,
    @SerializedName("meta") val metaEntity: MetaEntity?,
    @SerializedName("links") val linksEntity: LinksEntity?,
)