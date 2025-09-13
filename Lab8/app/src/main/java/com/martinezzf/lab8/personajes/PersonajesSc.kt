package com.martinezzf.lab8.personajes

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.martinezzf.lab8.datos.CharacterDb
import com.martinezzf.lab8.Personajes.CharacterRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersScreen(onTap: (Int) -> Unit) {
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
        val db = remember { CharacterDb() }
        val chars = remember { db.getAllCharacters() }

        LazyColumn(Modifier.padding(pad)) {
            items(chars) { c ->
                CharacterRow(
                    character = c,
                    onClick = { onTap(c.id) }
                )
                Divider()
            }
        }
    }
}
