package com.jlbit.dragonballwiki.domain.model

data class Character(
    val id: Int,
    val name: String? = null,
    val image: String? = null,
    val ki: String? = null,
    val maxKi: String? = null,
    val race: String? = null,
    val gender: String? = null,
    val description: String? = null,
    val affiliation: String? = null,
    val originPlanet: List<Planet>? = null,
    val transformations: List<Transformation>? = null
)