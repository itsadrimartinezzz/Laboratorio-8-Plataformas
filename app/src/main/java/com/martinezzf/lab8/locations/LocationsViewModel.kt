package com.martinezzf.lab8.locations

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.martinezzf.lab8.datos.LocationEntity
import com.martinezzf.lab8.datos.LocationsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class LocationsScreenState(
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val data: List<LocationEntity> = emptyList()
)

class LocationsViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = LocationsRepository(app)

    private val _state = MutableStateFlow(LocationsScreenState())
    val state: StateFlow<LocationsScreenState> = _state

    init { fetchData() }

    fun fetchData() = viewModelScope.launch {
        try {
            _state.value = _state.value.copy(isLoading = true, isError = false)
            val items = repo.getAll()
            _state.value = LocationsScreenState(isLoading = false, data = items)
        } catch (e: Exception) {
            _state.value = LocationsScreenState(isLoading = false, isError = true)
        }
    }
}
