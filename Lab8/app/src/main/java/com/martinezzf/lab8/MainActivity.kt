package com.martinezzf.lab8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import androidx.navigation.toRoute
import com.martinezzf.lab8.log.LoginScreen
import com.martinezzf.lab8.personajes.CharactersScreen
import com.martinezzf.lab8.info.DetallePersonaje

@Serializable object LoginRoute
@Serializable object CharactersRoute
@Serializable data class CharacterDetailRoute(val id: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val nav = rememberNavController()
                NavHost(navController = nav, startDestination = LoginRoute) {
                    composable<LoginRoute> {
                        LoginScreen(
                            onStart = {
                                nav.navigate(CharactersRoute) {
                                    popUpTo(LoginRoute) { inclusive = true }
                                }
                            }
                        )
                    }
                    composable<CharactersRoute> {
                        CharactersScreen(
                            onTap = { id -> nav.navigate(CharacterDetailRoute(id)) }
                        )
                    }
                    composable<CharacterDetailRoute> { backStackEntry ->
                        val args = backStackEntry.toRoute<CharacterDetailRoute>()
                        DetallePersonaje(
                            id = args.id,
                            onBack = { nav.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
