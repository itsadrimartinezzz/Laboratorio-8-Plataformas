package com.martinezzf.lab8.datos

import com.martinezzf.lab8.datos.remote.CharacterDto

fun CharacterDto.toEntity() = CharacterEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    gender = gender,
    image = image
)
