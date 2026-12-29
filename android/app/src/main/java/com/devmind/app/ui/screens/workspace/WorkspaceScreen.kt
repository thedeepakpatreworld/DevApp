package com.devmind.app.ui.screens.workspace

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
fun WorkspaceScreen(nav: NavController, projectId: String, vm: WorkspaceViewModel = hiltViewModel()) {
    val project by vm.project.collectAsState()
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(project?.name ?: "Project", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        Text(project?.targetType ?: "", color = TextSecondary)
        Card(colors = CardDefaults.cardColors(containerColor = SurfaceCard), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp)) {
                Text("Build status: idle", color = TextSecondary)
                Text("Agent task status: none", color = TextSecondary)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { nav.navigate(Route.FileExplorer.create(projectId)) }) { Text("Files") }
            Button(onClick = { nav.navigate(Route.Terminal.create(projectId)) }) { Text("Terminal") }
            Button(onClick = { nav.navigate(Route.Preview.create(projectId)) }) { Text("Preview") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { nav.navigate(Route.CodeViewer.create(projectId, "README.md")) }) { Text("Code") }
            OutlinedButton(onClick = { nav.navigate(Route.AgentActivity.create("run-1")) }) { Text("Agents") }
            OutlinedButton(onClick = { nav.navigate(Route.ProjectHistory.create(projectId)) }) { Text("History") }
        }
        OutlinedButton(onClick = { nav.navigate(Route.Chat.create()) }) { Text("Open AI Chat") }
    }
}