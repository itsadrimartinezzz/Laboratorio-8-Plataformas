package com.martinezzf.lab8.personajes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.martinezzf.lab8.Character
import com.martinezzf.lab8.core.ViewState
import com.martinezzf.lab8.datos.AppDatabase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class CharactersViewModel(app: Application) : AndroidViewModel(app) {

    private val _state = MutableStateFlow(ViewState<List<Character>>(isLoading = true))
    val state: StateFlow<ViewState<List<Character>>> = _state

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = ViewState(isLoading = true)
            delay(4000) // 4s listado
            val r = Random.nextInt(1, 11)
            if (r % 2 == 0) {
                val db = AppDatabase.get(getApplication())
                val list = db.characterDao().getAll().map {
                    Character(it.id, it.name, it.status, it.species, it.gender, it.image)
                }
                _state.value = ViewState(isLoading = false, data = list)
            } else {
                _state.value = ViewState(isLoading = false, hasError = true)
            }
        }
    }

    fun failNow() {
        _state.value = ViewState(isLoading = false, hasError = true)
    }
}
