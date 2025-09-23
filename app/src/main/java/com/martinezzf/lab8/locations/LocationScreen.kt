package com.martinezzf.lab8.locations

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.martinezzf.lab8.LocationListItem
import com.martinezzf.lab8.datos.LocationDb

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationsScreen(onTap: (Int) -> Unit) {
    val db = remember { LocationDb() }
    val locations = remember { db.getAllLocations() } // :contentReference[oaicite:2]{index=2}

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
        LazyColumn(Modifier.padding(pad)) {
            items(locations) { loc ->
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
