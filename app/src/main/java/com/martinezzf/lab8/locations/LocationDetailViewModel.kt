package com.martinezzf.lab8.locations

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.martinezzf.lab8.datos.LocationEntity
import com.martinezzf.lab8.datos.LocationsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class LocationProfileState(
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val data: LocationEntity? = null
)

class LocationDetailViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = LocationsRepository(app)

    private val _state = MutableStateFlow(LocationProfileState())
    val state: StateFlow<LocationProfileState> = _state

    fun load(id: Int) = viewModelScope.launch {
        try {
            _state.value = LocationProfileState(isLoading = true)
            val item = repo.getById(id)
            _state.value = LocationProfileState(isLoading = false, data = item)
        } catch (e: Exception) {
            _state.value = LocationProfileState(isLoading = false, isError = true)
        }
    }
}
