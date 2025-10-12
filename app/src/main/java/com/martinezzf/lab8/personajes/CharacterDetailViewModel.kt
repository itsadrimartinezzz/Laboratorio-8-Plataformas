package com.martinezzf.lab8.personajes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.martinezzf.lab8.Character
import com.martinezzf.lab8.core.ViewState
import com.martinezzf.lab8.datos.AppDatabase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class CharacterDetailViewModel(
    app: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(app) {

    private val id: Int = savedStateHandle["id"] ?: 0
    private val _state = MutableStateFlow(ViewState<Character>(isLoading = true))
    val state: StateFlow<ViewState<Character>> = _state

    init { load() }

    fun load() = viewModelScope.launch {
        _state.value = ViewState(isLoading = true)
        delay(2000)
        if (Random.nextInt(1, 11) % 2 == 0) {
            val e = AppDatabase.get(getApplication()).characterDao().getById(id)
            _state.value = ViewState(isLoading = false,
                data = Character(e.id, e.name, e.status, e.species, e.gender, e.image))
        } else {
            _state.value = ViewState(isLoading = false, hasError = true)
        }
    }

    fun failNow() { _state.value = ViewState(isLoading = false, hasError = true) }
}
