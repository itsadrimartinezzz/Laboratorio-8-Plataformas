package com.martinezzf.lab8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

import com.martinezzf.lab8.log.LoginScreen
import com.martinezzf.lab8.info.DetallePersonaje
import com.martinezzf.lab8.locations.LocationsScreen
import com.martinezzf.lab8.locations.LocationDetailScreen
import com.martinezzf.lab8.profile.ProfileScreen


import com.martinezzf.lab8.personajes.CharactersScreen
import com.martinezzf.lab8.datos.AppDatabase

import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers

@Serializable object LoginRoute
@Serializable object MainRoute

@Serializable object CharactersRoot
@Serializable object CharactersListRoute
@Serializable data class CharacterDetailRoute(val id: Int)

@Serializable object LocationsRoot
@Serializable object LocationsListRoute
@Serializable data class LocationDetailRoute(val id: Int)

@Serializable object ProfileRoute

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {


            LaunchedEffect(Unit) {
                val db = AppDatabase.get(applicationContext)
                withContext(Dispatchers.IO) {
                    db.characterDao().getAll()
                    db.locationDao().getAll()
                }
            }

            MaterialTheme {
                val nav = rememberNavController()

                NavHost(navController = nav, startDestination = LoginRoute) {

                    composable<LoginRoute> {
                        LoginScreen(
                            onStart = {
                                nav.navigate(MainRoute) {
                                    popUpTo(LoginRoute) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable<MainRoute> {
                        MainScaffold { innerNav ->
                            NavHost(
                                navController = innerNav,
                                startDestination = CharactersRoot
                            ) {
                                // Characters
                                navigation<CharactersRoot>(startDestination = CharactersListRoute) {
                                    composable<CharactersListRoute> {
                                        CharactersScreen(
                                            onTap = { id -> innerNav.navigate(CharacterDetailRoute(id)) }
                                        )
                                    }
                                    composable<CharacterDetailRoute> { entry ->
                                        val args = entry.toRoute<CharacterDetailRoute>()
                                        DetallePersonaje(
                                            id = args.id,
                                            onBack = { innerNav.popBackStack() }
                                        )
                                    }
                                }

                                // Locations
                                navigation<LocationsRoot>(startDestination = LocationsListRoute) {
                                    composable<LocationsListRoute> {
                                        LocationsScreen(
                                            onTap = { id -> innerNav.navigate(LocationDetailRoute(id)) }
                                        )
                                    }
                                    composable<LocationDetailRoute> { entry ->
                                        val args = entry.toRoute<LocationDetailRoute>()
                                        LocationDetailScreen(
                                            id = args.id,
                                            onBack = { innerNav.popBackStack() }
                                        )
                                    }
                                }

                                // Profile
                                composable<ProfileRoute> {
                                    ProfileScreen(
                                        onLogout = {
                                            nav.navigate(LoginRoute) {
                                                popUpTo(MainRoute) { inclusive = true }
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
