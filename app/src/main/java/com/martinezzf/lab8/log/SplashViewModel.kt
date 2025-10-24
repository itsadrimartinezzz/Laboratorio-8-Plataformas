package com.martinezzf.lab8.log

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.martinezzf.lab8.datos.AuthStatus
import com.martinezzf.lab8.datos.UserPrefsRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch


class SplashViewModel(app: Application) : AndroidViewModel(app) {

    private val prefs = UserPrefsRepository(app)

    sealed interface NavTarget {
        data object ToLogin : NavTarget
        data object ToLogged : NavTarget
    }

    private val _nav = MutableSharedFlow<NavTarget>(replay = 1)
    val nav: SharedFlow<NavTarget> = _nav

    init {
        viewModelScope.launch {
            try {
                prefs.userPrefs.collectLatest { up ->
                    if (up.authStatus == AuthStatus.LOGGED_IN) {
                        _nav.emit(NavTarget.ToLogged)
                    } else {
                        _nav.emit(NavTarget.ToLogin)
                    }
                }
            } catch (_: Exception) {

                _nav.emit(NavTarget.ToLogin)
            }
        }
    }
}
