package com.martinezzf.lab8.locations

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.martinezzf.lab8.core.ErrorLayout
import com.martinezzf.lab8.core.LoadingLayout

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationDetailScreen(id: Int, onBack: () -> Unit) {
    val vm: LocationDetailViewModel = viewModel()
    val ui by vm.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Location details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "back",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { pad ->
        when {
            ui.isLoading -> LoadingLayout("Cargando ubicación...") { vm.failNow() }
            ui.hasError -> ErrorLayout(onRetry = { vm.load() })
            else -> {
                val loc = ui.data!!
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(pad)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(loc.name, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(20.dp))
                    DetailRow("ID:", loc.id.toString())
                    DetailRow("Type:", loc.type)
                    DetailRow("Dimensions:", loc.dimension)
                }
            }
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        Text(value, fontWeight = FontWeight.Medium)
    }
}
