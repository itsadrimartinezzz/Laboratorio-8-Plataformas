package com.martinezzf.lab8.ui.theme

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.TagFaces
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.martinezzf.lab8.info.DetallePersonaje
import com.martinezzf.lab8.locations.LocationDetailScreen
import com.martinezzf.lab8.locations.LocationsScreen
import com.martinezzf.lab8.nav.CharacterDetailRoute
import com.martinezzf.lab8.nav.CharactersRoute
import com.martinezzf.lab8.nav.LocationDetailRoute
import com.martinezzf.lab8.nav.LocationsRoute
import com.martinezzf.lab8.nav.ProfileRoute
import com.martinezzf.lab8.personajes.CharactersScreen
import com.martinezzf.lab8.profile.ProfileScreen

@Composable
fun MainScaffold(
    onLogout: () -> Unit = {}
) {
    val nav = rememberNavController()
    val backStack by nav.currentBackStackEntryAsState()
    val currentDest = backStack?.destination

    Scaffold(
        bottomBar = {
            if (shouldShowBottomBar(currentDest)) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentDest.isInHierarchy(CharactersRoute::class.java.name),
                        onClick = {
                            nav.navigate(CharactersRoute) {
                                popUpTo(CharactersRoute) { inclusive = false }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(Icons.Filled.TagFaces, contentDescription = "Characters") },
                        label = { Text("Characters") }
                    )
                    NavigationBarItem(
                        selected = currentDest.isInHierarchy(LocationsRoute::class.java.name),
                        onClick = {
                            nav.navigate(LocationsRoute) {
                                popUpTo(CharactersRoute) { inclusive = false }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(Icons.Filled.LocationOn, contentDescription = "Locations") },
                        label = { Text("Locations") }
                    )
                    NavigationBarItem(
                        selected = currentDest.isInHierarchy(ProfileRoute::class.java.name),
                        onClick = {
                            nav.navigate(ProfileRoute) {
                                popUpTo(CharactersRoute) { inclusive = false }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(Icons.Filled.AccountCircle, contentDescription = "Profile") },
                        label = { Text("Profile") }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = nav,
            startDestination = CharactersRoute,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable<CharactersRoute> {
                CharactersScreen(
                    onTap = { id -> nav.navigate(CharacterDetailRoute(id)) }
                )
            }
            composable<CharacterDetailRoute> { entry ->
                val args = entry.toRoute<CharacterDetailRoute>()
                DetallePersonaje(
                    id = args.id,
                    onBack = { nav.popBackStack() }
                )
            }
            composable<LocationsRoute> {
                LocationsScreen(
                    onTap = { id -> nav.navigate(LocationDetailRoute(id)) }
                )
            }
            composable<LocationDetailRoute> { entry ->
                val args = entry.toRoute<LocationDetailRoute>()
                LocationDetailScreen(
                    id = args.id,
                    onBack = { nav.popBackStack() }
                )
            }
            composable<ProfileRoute> {
                ProfileScreen(
                    navController = nav,
                    onLogout = onLogout
                )
            }
        }
    }
}

private fun shouldShowBottomBar(dest: NavDestination?): Boolean {
    if (dest == null) return true
    val r = dest.route ?: return true
    if (r.contains("CharacterDetailRoute")) return false
    if (r.contains("LocationDetailRoute")) return false
    return true
}

private fun NavDestination?.isInHierarchy(routeKey: String): Boolean {
    if (this == null) return false
    return hierarchy.any { it.route?.contains(routeKey) == true }
}
