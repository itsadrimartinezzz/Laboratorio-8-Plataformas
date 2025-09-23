package com.martinezzf.lab8.log

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun FooterName(modifier: Modifier = Modifier) {
    Text(
        text = "Adriana Martinez – 24086",
        style = MaterialTheme.typography.bodyMedium,
        modifier = modifier
    )
}
