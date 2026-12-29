package com.devmind.app.ui.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.navigation.Route
import com.devmind.app.ui.theme.Background
import com.devmind.app.ui.theme.Primary
import com.devmind.app.ui.theme.TextPrimary

@Composable
fun SplashScreen(nav: NavController, vm: SplashViewModel = hiltViewModel()) {
    val ready by vm.ready.collectAsState()
    LaunchedEffect(ready) {
        if (ready) nav.navigate(Route.Onboarding.path) {
            popUpTo(Route.Splash.path) { inclusive = true }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Background, com.devmind.app.ui.theme.SurfaceDark))),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.layout.Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("DevMind AI", color = TextPrimary, fontSize = 34.sp, fontWeight = FontWeight.Bold)
            Text("Local-first AI coding", color = com.devmind.app.ui.theme.TextSecondary, fontSize = 14.sp)
            CircularProgressIndicator(color = Primary, modifier = Modifier)
        }
    }
}