package com.martinezzf.lab8.log

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.martinezzf.lab8.R

@Composable
fun LoginScreen(
    onStart: () -> Unit,
    vm: LoginViewModel = viewModel()
) {
    var name by remember { mutableStateOf("") }

    // TODO: quita el logo si no lo quieres; el formulario igual quedará centrado.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(R.drawable.rm),
                contentDescription = "Rick and Morty",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .heightIn(min = 120.dp, max = 200.dp),
                contentScale = ContentScale.Fit
            )

            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    vm.name = it
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nombre") },
                singleLine = true
            )

            Button(
                onClick = {
                    vm.onLoginClick(
                        onSuccess = onStart,
                        onError = {  }
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                enabled = name.isNotBlank()
            ) {
                Text("Entrar")
            }
        }
    }
}
