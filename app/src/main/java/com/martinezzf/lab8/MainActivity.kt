package com.martinezzf.lab8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.martinezzf.lab8.log.LoginScreen
import com.martinezzf.lab8.log.SplashScreen
import com.martinezzf.lab8.log.WelcomeScreen
import com.martinezzf.lab8.ui.theme.MainScaffold
import com.martinezzf.lab8.nav.LoginRoute
import com.martinezzf.lab8.nav.MainRoute
import com.martinezzf.lab8.nav.SplashRoute
import com.martinezzf.lab8.nav.WelcomeRoute

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                val nav = rememberNavController()

                NavHost(
                    navController = nav,
                    startDestination = SplashRoute
                ) {

                    composable<SplashRoute> {
                        SplashScreen(
                            goToLogin = {
                                nav.navigate(WelcomeRoute) {
                                    popUpTo(SplashRoute) { inclusive = true }
                                    launchSingleTop = true
                                }
                            },
                            goToMain = {
                                nav.navigate(MainRoute) {
                                    popUpTo(SplashRoute) { inclusive = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }


                    composable<WelcomeRoute> {
                        WelcomeScreen(
                            onStart = {
                                nav.navigate(LoginRoute) {
                                    popUpTo(WelcomeRoute) { inclusive = false }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }


                    composable<LoginRoute> {
                        LoginScreen(
                            onStart = {
                                nav.navigate(MainRoute) {
                                    popUpTo(WelcomeRoute) { inclusive = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }


                    composable<MainRoute> {

                        MainScaffold(
                            onLogout = {
                                nav.navigate(LoginRoute) {

                                    popUpTo(SplashRoute) { inclusive = false }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
