package com.martinezzf.lab8.locations

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.martinezzf.lab8.core.ViewState
import com.martinezzf.lab8.datos.AppDatabase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class LocationDetailViewModel(
    app: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(app) {

    private val id: Int = savedStateHandle["id"] ?: 0

    private val _state = MutableStateFlow(ViewState<Location>(isLoading = true))
    val state: StateFlow<ViewState<Location>> = _state

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = ViewState(isLoading = true)
            delay(2000)
            val random = Random.nextInt(1, 11)
            if (random % 2 == 0) {
                val db = AppDatabase.get(getApplication())
                val e = db.locationDao().getById(id)
                _state.value = ViewState(
                    isLoading = false,
                    data = Location(e.id, e.name, e.type, e.dimension)
                )
            } else {
                _state.value = ViewState(isLoading = false, hasError = true)
            }
        }
    }

    fun failNow() {
        _state.value = ViewState(isLoading = false, hasError = true)
    }
}
