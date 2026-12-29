package com.devmind.app.ui.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.navigation.Route
import com.devmind.app.ui.theme.SurfaceCard
import com.devmind.app.ui.theme.TextPrimary
import com.devmind.app.ui.theme.TextSecondary

@Composable
fun DashboardScreen(nav: NavController, vm: DashboardViewModel = hiltViewModel()) {
    val projects by vm.projects.collectAsState()
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Dashboard", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { nav.navigate(Route.NewProject.path) }) { Text("New Project") }
                Button(onClick = { nav.navigate(Route.Projects.path) }) { Text("Continue Project") }
                OutlinedButton(onClick = { nav.navigate(Route.Chat.create()) }) { Text("AI Chat") }
            }
        }
        item {
            Text("Project Statistics", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
            Card(colors = CardDefaults.cardColors(containerColor = SurfaceCard), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text("Active projects: ${projects.size}", color = TextSecondary)
                    Text("Total: ${projects.size}", color = TextSecondary)
                }
            }
        }
        item {
            Text("Active Agents", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
            Card(colors = CardDefaults.cardColors(containerColor = SurfaceCard), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text("Coder: running", color = com.devmind.app.ui.theme.Secondary)
                    Text("Reviewer: idle", color = TextSecondary)
                }
            }
        }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Recent Projects", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                OutlinedButton(onClick = { nav.navigate(Route.Projects.path) }) { Text("View all") }
            }
        }
        items(projects.take(5)) { p ->
            Card(colors = CardDefaults.cardColors(containerColor = SurfaceCard), modifier = Modifier.fillMaxWidth(),
                onClick = { nav.navigate(Route.Workspace.create(p.id)) }) {
                Column(Modifier.padding(12.dp)) {
                    Text(p.name, color = TextPrimary, style = MaterialTheme.typography.titleMedium)
                    Text(p.targetType, color = TextSecondary, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        if (projects.isEmpty()) {
            item { Text("No projects yet. Create one.", color = TextSecondary) }
        }
        item {
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { nav.navigate(Route.Settings.path) }) { Text("Settings") }
                OutlinedButton(onClick = { nav.navigate(Route.ModelSettings.path) }) { Text("Models") }
                OutlinedButton(onClick = { nav.navigate(Route.Skills.path) }) { Text("Skills") }
            }
        }
    }
}