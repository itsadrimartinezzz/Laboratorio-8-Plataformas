package com.martinezzf.lab8.personajes

import androidx.compose.runtime.Composable

@Composable
fun PersonajesSc(
    onItemClick: (Int) -> Unit
) {
    CharactersScreen(onTap = onItemClick)
}
