package com.martinezzf.lab8.locations

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.martinezzf.lab8.ErrorLayout
import com.martinezzf.lab8.LoadingLayout

@Composable
fun LocationDetailScreen(
    id: Int,
    onBack: () -> Unit,
    vm: LocationDetailViewModel = viewModel()
) {
    val state by vm.state.collectAsStateWithLifecycle()

    LaunchedEffect(id) { vm.load(id) }

    when {
        state.isLoading -> LoadingLayout()
        state.isError   -> ErrorLayout({ vm.load(id) })
        else -> {
            val data = state.data ?: return
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Location", style = MaterialTheme.typography.titleLarge)
                Divider()
                Text("ID: ${data.id}")
                Text("Nombre: ${data.name}")
                Text("Tipo: ${data.type}")
                Text("Dimensión: ${data.dimension}")
                Spacer(Modifier.weight(1f))
                Button(
                    onClick = onBack,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .align(Alignment.CenterHorizontally)
                ) { Text("Volver") }
            }
        }
    }
}
