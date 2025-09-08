package com.jlbit.dragonballwiki.data

import com.jlbit.dragonballwiki.data.entity.CharacterEntity
import com.jlbit.dragonballwiki.data.entity.PlanetEntity
import com.jlbit.dragonballwiki.data.entity.TransformationEntity
import com.jlbit.dragonballwiki.domain.model.Character
import com.jlbit.dragonballwiki.domain.model.Planet
import com.jlbit.dragonballwiki.domain.model.Transformation

fun CharacterEntity.toCharacter(): Character {
    return Character(
        id = this.id,
        name = this.name,
        image = this.image,
        ki = this.ki,
        maxKi = this.maxKi,
        race = this.race,
        gender = this.gender,
        description = this.description,
        affiliation = this.affiliation,
        originPlanet = this.originPlanetEntity?.map { it.toPlanet() },
        transformations = this.transformationEntities?.map { it.toTransformation() }
    )
}

fun TransformationEntity.toTransformation(): Transformation {
    return Transformation(
        id = this.id,
        name = this.name,
        image = this.image,
        ki = this.ki,
    )
}

fun PlanetEntity.toPlanet(): Planet {
    return Planet(
        id = this.id,
        name = this.name,
        image = this.image,
        isDestroyed = this.isDestroyed,
        description = this.description,
        characters = this.characterEntities?.map { it.toCharacter() },
    )
}