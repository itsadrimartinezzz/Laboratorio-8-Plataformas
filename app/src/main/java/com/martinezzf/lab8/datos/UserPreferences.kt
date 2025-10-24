package com.martinezzf.lab8.datos

data class UserPreferences(
    val userName: String = "",
    val authStatus: AuthStatus = AuthStatus.LOGGED_OUT
)

