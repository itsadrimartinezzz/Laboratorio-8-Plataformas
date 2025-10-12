package com.martinezzf.lab8.core

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun LoadingLayout(
    message: String,
    onTapToFail: (() -> Unit)? = null
) {
    val base = Modifier.fillMaxSize().padding(24.dp)
    val clickable = if (onTapToFail != null) {
        base.clickable { onTapToFail() }
    } else {
        base
    }

    Box(clickable) {
        Column(
            Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressIndicator()
            Spacer(Modifier.height(16.dp))
            Text(message, textAlign = TextAlign.Center)


            if (onTapToFail != null) {
                Spacer(Modifier.height(8.dp))
                Text(
                    "(Al no cargar rapido presione la pantalla para reintentarlo)",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
fun ErrorLayout(
    message: String = "Ocurrió un error al obtener la información.",
    onRetry: () -> Unit
) {
    Box(Modifier.fillMaxSize().padding(24.dp)) {
        Column(
            Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(message, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))
            Button(onClick = onRetry) { Text("Reintentar") }
        }
    }
}
