package com.martinezzf.lab8.personajes

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.martinezzf.lab8.core.ErrorLayout
import com.martinezzf.lab8.core.LoadingLayout
import com.martinezzf.lab8.personajes.CharacterRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersScreen(onTap: (Int) -> Unit) {
    val vm: CharactersViewModel = viewModel()
    val ui by vm.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Characters") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { pad ->
        when {
            ui.isLoading -> LoadingLayout("Cargando personajes...") { vm.failNow() }
            ui.hasError  -> ErrorLayout(onRetry = { vm.load() })
            else -> {
                val list = ui.data.orEmpty()
                LazyColumn(Modifier.padding(pad)) {
                    items(list) { c ->
                        CharacterRow(character = c, onClick = { onTap(c.id) })
                        Divider()
                    }
                }
            }
        }
    }
}
