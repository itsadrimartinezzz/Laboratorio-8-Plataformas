package com.martinezzf.lab8.log

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun SplashScreen(
    goToLogin: () -> Unit,
    goToMain: () -> Unit,
    vm: SplashViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        vm.nav.collectLatest { target ->
            when (target) {
                SplashViewModel.NavTarget.ToLogin -> goToLogin()
                SplashViewModel.NavTarget.ToLogged -> goToMain()
            }
        }
    }

    Box(Modifier.fillMaxSize()) {
        CircularProgressIndicator()
    }
}
