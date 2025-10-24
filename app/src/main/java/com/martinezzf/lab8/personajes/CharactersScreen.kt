package com.martinezzf.lab8.personajes

import androidx.compose.foundation.Image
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.martinezzf.lab8.ErrorLayout
import com.martinezzf.lab8.LoadingLayout
import com.martinezzf.lab8.R
import com.martinezzf.lab8.datos.CharacterEntity

@Composable
fun CharactersScreen(
    onTap: (Int) -> Unit,
    vm: CharactersViewModel = viewModel()
) {

    val state by vm.state.collectAsStateWithLifecycle()

    when {
        state.isLoading -> LoadingLayout()

        state.isError   -> ErrorLayout({ vm.fetchData() })
        else            -> CharactersList(state.data, onTap)
    }
}

@Composable
private fun CharactersList(
    items: List<CharacterEntity>,
    onItemClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(items) { c ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onItemClick(c.id) }
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                if (c.image.isNotBlank()) {
                    AsyncImage(
                        model = c.image,
                        contentDescription = c.name,
                        modifier = Modifier
                            .size(56.dp)
                            .padding(end = 12.dp),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Image(
                        painter = painterResource(R.drawable.rm),
                        contentDescription = c.name,
                        modifier = Modifier
                            .size(56.dp)
                            .padding(end = 12.dp),
                        contentScale = ContentScale.Fit
                    )
                }
                Column(Modifier.weight(1f)) {
                    Text(c.name, style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(2.dp))
                    Text(
                        "${c.species} • ${c.status} • ${c.gender}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            Divider()
        }
    }
}
