package com.devmind.app.ui.screens.projects

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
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
fun ProjectsScreen(nav: NavController, vm: ProjectsViewModel = hiltViewModel()) {
    val projects by vm.projects.collectAsState()
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("My Projects", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
            Button(onClick = { nav.navigate(Route.NewProject.path) }) { Text("New") }
        }
        Spacer(Modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(projects) { p ->
                Card(colors = CardDefaults.cardColors(containerColor = SurfaceCard), modifier = Modifier.fillMaxWidth(),
                    onClick = { nav.navigate(Route.Workspace.create(p.id)) }) {
                    Column(Modifier.padding(12.dp)) {
                        Text(p.name, color = TextPrimary, style = MaterialTheme.typography.titleMedium)
                        Text("${p.targetType} • ${p.status}", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            if (projects.isEmpty()) {
                item { Text("No projects yet.", color = TextSecondary) }
            }
        }
    }
}