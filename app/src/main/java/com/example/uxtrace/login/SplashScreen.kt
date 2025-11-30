package com.example.uxtrace.login


import android.window.SplashScreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.uxtrace.LoginScreen
import kotlinx.coroutines.delay

import com.example.uxtrace.R


private const val SPLASH_DURATION = 2700L

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.screen),
            contentDescription = "Splash Logo",
            modifier = Modifier.fillMaxSize()
        )
    }

    // LOGIC: Waktu dan Trigger
    LaunchedEffect(key1 = true) {
        delay(SPLASH_DURATION)
        onTimeout()
    }
}
