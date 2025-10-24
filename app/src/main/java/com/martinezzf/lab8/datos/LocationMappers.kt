package com.martinezzf.lab8.datos

import com.martinezzf.lab8.datos.remote.LocationDto

fun LocationDto.toEntity() = LocationEntity(
    id = id,
    name = name,
    type = type,
    dimension = dimension
)
