package com.martinezzf.lab8.datos

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private const val DATASTORE_NAME = "user_prefs"

private val Context.userPrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = DATASTORE_NAME)

class UserPrefsRepository(private val context: Context) {

    private object Keys {
        val USER_NAME = stringPreferencesKey("user_name")
        val AUTH_STATUS = intPreferencesKey("auth_status")
    }


    val userPrefs: Flow<UserPreferences> =
        context.userPrefsDataStore.data
            .catch { e ->
                if (e is IOException) emit(emptyPreferences()) else throw e
            }
            .map { prefs ->
                val name = prefs[Keys.USER_NAME] ?: ""
                val statusRaw = prefs[Keys.AUTH_STATUS] ?: 0
                val status = if (statusRaw == 1) AuthStatus.LOGGED_IN else AuthStatus.LOGGED_OUT
                UserPreferences(name, status)
            }


    suspend fun login(userName: String) {
        context.userPrefsDataStore.edit { prefs ->
            prefs[Keys.USER_NAME] = userName
            prefs[Keys.AUTH_STATUS] = 1
        }
    }


    suspend fun logout() {
        context.userPrefsDataStore.edit { prefs ->
            prefs[Keys.USER_NAME] = ""
            prefs[Keys.AUTH_STATUS] = 0
        }
    }
}
