package com.devmind.app.ui.screens.models

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.ui.theme.SurfaceCard
import com.devmind.app.ui.theme.TextPrimary
import com.devmind.app.ui.theme.TextSecondary

@Composable
fun ModelSettingsScreen(nav: NavController, vm: ModelSettingsViewModel = hiltViewModel()) {
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text("Model Settings", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        Spacer(Modifier.height(8.dp))
        Text("Routing: prefer_local=${vm.policy["prefer_local"]}, allow_paid=${vm.policy["allow_paid"]}", color = TextSecondary)
        Spacer(Modifier.height(8.dp))
        LazyColumn(verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)) {
            items(vm.models) { m ->
                Card(colors = CardDefaults.cardColors(containerColor = SurfaceCard), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(m.displayName, color = TextPrimary, style = MaterialTheme.typography.titleMedium)
                        Text("${m.provider} • ${if (m.isLocal) "local" else "cloud"} • ${if (m.available) "available" else "unavailable"}", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
                        Text("ctx: ${m.contextWindow} • ${m.capabilities.joinToString()}", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}