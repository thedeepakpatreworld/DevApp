package com.devmind.app.ui.screens.localnode

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.ui.theme.TextPrimary
import com.devmind.app.ui.theme.TextSecondary

@Composable
fun LocalNodeScreen(nav: NavController, vm: LocalNodeViewModel = hiltViewModel()) {
    val node by vm.node.collectAsState()
    val connecting by vm.connecting.collectAsState()
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text("Local PC Connection", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        Spacer(Modifier.height(8.dp))
        Text("Name: ${node.name}", color = TextSecondary)
        Text("Platform: ${node.platform}", color = TextSecondary)
        Text("Online: ${node.online}", color = if (node.online) com.devmind.app.ui.theme.SuccessGreen else com.devmind.app.ui.theme.ErrorRed)
        Text("Ollama: ${if (node.ollamaReachable) "reachable" else "unreachable"} (${node.modelsCount} models)", color = TextSecondary)
        Text("Capabilities: ${node.capabilities.joinToString()}", color = TextSecondary)
        Spacer(Modifier.height(12.dp))
        Button(onClick = { vm.reconnect() }, enabled = !connecting) { Text(if (connecting) "Connecting..." else "Reconnect") }
    }
}