package com.devmind.app.ui.screens.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.navigation.Route
import com.devmind.app.ui.theme.TextPrimary
import com.devmind.app.ui.theme.TextSecondary

@Composable
fun OnboardingScreen(nav: NavController, vm: OnboardingViewModel = hiltViewModel()) {
    val page by vm.page.collectAsState()
    val (title, desc) = vm.pages[page]
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(title, style = MaterialTheme.typography.headlineLarge, color = TextPrimary, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text(desc, style = MaterialTheme.typography.bodyLarge, color = TextSecondary)
        Spacer(Modifier.height(40.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = { vm.skip(); nav.navigate(Route.Login.path) }) { Text("Skip") }
            if (page < vm.pages.lastIndex) {
                Button(onClick = { vm.next() }) { Text("Next") }
            } else {
                Button(onClick = { nav.navigate(Route.Login.path) }) { Text("Get started") }
            }
        }
    }
}