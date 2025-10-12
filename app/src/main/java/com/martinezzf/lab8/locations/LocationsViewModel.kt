package com.martinezzf.lab8.locations

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.martinezzf.lab8.core.ViewState
import com.martinezzf.lab8.datos.AppDatabase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class LocationsViewModel(app: Application) : AndroidViewModel(app) {

    private val _state = MutableStateFlow(ViewState<List<Location>>(isLoading = true))
    val state: StateFlow<ViewState<List<Location>>> = _state

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = ViewState(isLoading = true)
            delay(4000)
            val random = Random.nextInt(1, 11)
            if (random % 2 == 0) {
                val db = AppDatabase.get(getApplication())
                val list = db.locationDao().getAll().map {
                    Location(it.id, it.name, it.type, it.dimension)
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
