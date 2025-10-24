package com.martinezzf.lab8.log

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.martinezzf.lab8.datos.UserPrefsRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)

class LoginViewModel(app: Application) : AndroidViewModel(app) {

    private val prefs = UserPrefsRepository(app)

    private val _state = MutableStateFlow(LoginUiState())
    val state: StateFlow<LoginUiState> = _state

    var name: String = ""

    fun onLoginClick(
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) = viewModelScope.launch {
        if (name.isBlank()) {
            onError("Ingresa tu nombre")
            return@launch
        }

        try {
            _state.value = LoginUiState(isLoading = true)

            prefs.login(name.trim())


            _state.value = LoginUiState(isLoading = false, error = null)
            onSuccess()

        } catch (e: Exception) {
            val msg = "Error al iniciar sesión: ${e.message}"
            _state.value = LoginUiState(isLoading = false, error = msg)
            onError(msg)
        }
    }
}
