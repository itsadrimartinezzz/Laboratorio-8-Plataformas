package com.martinezzf.lab8.log

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage

@Composable
fun LoginScreen(onStart: () -> Unit) {
    Scaffold { pad ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
        ) {
            SubcomposeAsyncImage(
                model = "https://1000logos.net/wp-content/uploads/2022/03/Rick-and-Morty.png",
                contentDescription = "Logo",
                modifier = Modifier.fillMaxSize(),
                loading = { CircularProgressIndicator(modifier = Modifier.align(Alignment.Center)) },
                error = { Box(Modifier.fillMaxSize().background(Color.Gray)) }
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Spacer(Modifier.height(160.dp))
                Button(onClick = onStart, modifier = Modifier.fillMaxWidth()) {
                    Text("Start")
                }
            }
            FooterName(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
            )
        }
    }
}
