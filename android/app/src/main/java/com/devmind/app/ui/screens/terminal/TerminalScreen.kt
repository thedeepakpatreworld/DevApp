package com.devmind.app.ui.screens.terminal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.ui.theme.CodeBg
import com.devmind.app.ui.theme.TextPrimary

@Composable
fun TerminalScreen(nav: NavController, projectId: String, vm: TerminalViewModel = hiltViewModel()) {
    val logs by vm.logs.collectAsState()
    val command by vm.command.collectAsState()
    val running by vm.running.collectAsState()
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text("Terminal", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        Spacer(Modifier.height(8.dp))
        LazyColumn(Modifier.weight(1f).background(CodeBg).padding(8.dp)) {
            items(logs) { line -> Text(line, color = Color(0xFF9CCC65), fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.bodySmall) }
        }
        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            OutlinedTextField(value = command, onValueChange = vm::setCommand, modifier = Modifier.weight(1f), placeholder = { Text("command") })
            Spacer(Modifier.width(8.dp))
            Button(onClick = { vm.run() }, enabled = !running) { Text(if (running) "..." else "Run") }
        }
        Spacer(Modifier.height(4.dp))
        Row {
            Button(onClick = { vm.clear() }) { Text("Clear") }
        }
    }
}