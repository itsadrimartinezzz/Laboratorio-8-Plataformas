package com.martinezzf.lab8.personajes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.martinezzf.lab8.datos.CharacterEntity
import com.martinezzf.lab8.datos.CharactersRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class CharactersScreenState(
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val data: List<CharacterEntity> = emptyList()
)

class CharactersViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = CharactersRepository(app)

    private val _state = MutableStateFlow(CharactersScreenState())
    val state: StateFlow<CharactersScreenState> = _state

    init { fetchData() }

    fun fetchData() = viewModelScope.launch {
        try {
            _state.value = _state.value.copy(isLoading = true, isError = false)
            val items = repo.getAll()
            _state.value = CharactersScreenState(isLoading = false, data = items)
        } catch (_: Exception) {
            _state.value = CharactersScreenState(isLoading = false, isError = true)
        }
    }
}
