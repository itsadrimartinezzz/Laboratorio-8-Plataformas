package com.martinezzf.lab8.locations

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.martinezzf.lab8.LocationListItem
import com.martinezzf.lab8.core.ErrorLayout
import com.martinezzf.lab8.core.LoadingLayout

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationsScreen(onTap: (Int) -> Unit) {
    val vm: LocationsViewModel = viewModel()
    val ui by vm.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Locations") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { pad ->
        when {

            ui.isLoading -> LoadingLayout("Cargando ubicaciones...") { }
            ui.hasError -> ErrorLayout(onRetry = { vm.load() })
            else -> {
                val list = ui.data.orEmpty()
                LazyColumn(Modifier.padding(pad)) {
                    items(list) { loc ->
                        LocationListItem(
                            name = loc.name,
                            type = loc.type,
                            onClick = { onTap(loc.id) }
                        )
                        Divider()
                    }
                }
            }
        }
    }
}
