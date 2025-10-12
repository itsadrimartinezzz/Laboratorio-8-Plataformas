package com.martinezzf.lab8.info

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

import com.martinezzf.lab8.personajes.Avatar
import com.martinezzf.lab8.core.ErrorLayout
import com.martinezzf.lab8.core.LoadingLayout
import com.martinezzf.lab8.personajes.CharacterDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetallePersonaje(id: Int, onBack: () -> Unit) {
    val vm: CharacterDetailViewModel = viewModel()
    val ui by vm.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Characters details") },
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
            ui.isLoading -> LoadingLayout("Cargando personaje...") { vm.failNow() }
            ui.hasError  -> ErrorLayout(onRetry = { vm.load() })
            else -> {
                val c = ui.data!!
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(pad)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Avatar(url = c.image, size = 120.dp)
                    Spacer(Modifier.height(12.dp))
                    Text(c.name, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(20.dp))
                    Info("Species", c.species)
                    Info("Status", c.status)
                    Info("Gender", c.gender)
                }
            }
        }
    }
}
