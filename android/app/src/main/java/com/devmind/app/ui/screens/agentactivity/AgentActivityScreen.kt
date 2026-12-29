package com.devmind.app.ui.screens.agentactivity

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
fun AgentActivityScreen(nav: NavController, runId: String, vm: AgentActivityViewModel = hiltViewModel()) {
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text("Agent Activity", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        Text("Run: $runId", color = TextSecondary)
        Spacer(Modifier.height(8.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(vm.steps) { s ->
                Card(colors = CardDefaults.cardColors(containerColor = SurfaceCard), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("#${s.seq} ${s.agent}", color = TextPrimary, style = MaterialTheme.typography.titleMedium)
                            Text(s.status, color = if (s.status == "succeeded") com.devmind.app.ui.theme.SuccessGreen else if (s.status == "running") com.devmind.app.ui.theme.WarningAmber else TextSecondary)
                        }
                        if (s.summary.isNotEmpty()) Text(s.summary, color = TextSecondary, style = MaterialTheme.typography.bodySmall)
                        Text("tokens in/out: ${s.tokensIn}/${s.tokensOut}", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}