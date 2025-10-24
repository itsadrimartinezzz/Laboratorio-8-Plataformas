package com.martinezzf.lab8.profile

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.martinezzf.lab8.datos.UserPrefsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ProfileScreenState(
    val userName: String = ""
)

class ProfileViewModel(app: Application) : AndroidViewModel(app) {

    private val prefs = UserPrefsRepository(app)

    val state = prefs.userPrefs
        .map { ProfileScreenState(userName = it.userName) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ProfileScreenState()
        )

    fun logout() {
        viewModelScope.launch {
            prefs.logout()
        }
    }
}
