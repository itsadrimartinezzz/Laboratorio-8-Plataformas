package com.martinezzf.lab8.nav

import kotlinx.serialization.Serializable

@Serializable object SplashRoute
@Serializable object WelcomeRoute
@Serializable object LoginRoute
@Serializable object MainRoute

@Serializable object CharactersRoute
@Serializable data class CharacterDetailRoute(val id: Int)

@Serializable object LocationsRoute
@Serializable data class LocationDetailRoute(val id: Int)

@Serializable object ProfileRoute
