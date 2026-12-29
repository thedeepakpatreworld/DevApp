package com.devmind.app.ui.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.ui.theme.TextPrimary
import com.devmind.app.ui.theme.TextSecondary

@Composable
fun SettingsScreen(nav: NavController, vm: SettingsViewModel = hiltViewModel()) {
    val localOnly by vm.localOnly.collectAsState()
    val theme by vm.theme.collectAsState()
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text("User Settings", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Local only", color = TextPrimary)
                Text("Prefer local models and execution.", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
            }
            Switch(checked = localOnly, onCheckedChange = vm::setLocalOnly)
        }
        Spacer(Modifier.height(8.dp))
        Text("Theme: $theme", color = TextSecondary)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)) {
            androidx.compose.material3.OutlinedButton(onClick = { vm.setTheme("dark") }) { Text("Dark") }
            androidx.compose.material3.OutlinedButton(onClick = { vm.setTheme("light") }) { Text("Light") }
        }
        Spacer(Modifier.height(16.dp))
        Text("About DevMind AI v0.1.0", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
    }
}