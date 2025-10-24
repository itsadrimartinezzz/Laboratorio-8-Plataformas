package com.martinezzf.lab8.locations

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.martinezzf.lab8.ErrorLayout
import com.martinezzf.lab8.LoadingLayout
import com.martinezzf.lab8.datos.LocationEntity

@Composable
fun LocationsScreen(
    onTap: (Int) -> Unit,
    vm: LocationsViewModel = viewModel()
) {
    val state by vm.state.collectAsStateWithLifecycle()
    when {
        state.isLoading -> LoadingLayout()
        state.isError   -> ErrorLayout(onRetryClick = vm::fetchData)
        else            -> LocationsList(state.data, onTap)
    }
}

@Composable
private fun LocationsList(
    items: List<LocationEntity>,
    onItemClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(items) { loc ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onItemClick(loc.id) }
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Text(loc.name, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(2.dp))
                Text("Tipo: ${loc.type}   •   Dimensión: ${loc.dimension}",
                    style = MaterialTheme.typography.bodyMedium)
            }
            Divider()
        }
    }
}
