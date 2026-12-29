package com.devmind.app.ui.screens.cloud

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
fun CloudSettingsScreen(nav: NavController, vm: CloudSettingsViewModel = hiltViewModel()) {
    val url by vm.serverUrl.collectAsState()
    val status by vm.status.collectAsState()
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text("Cloud Settings", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = url, onValueChange = vm::setUrl, label = { Text("Server URL") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        Text("Status: $status", color = TextSecondary)
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)) {
            Button(onClick = { vm.test() }) { Text("Test connection") }
            Button(onClick = { vm.save() }) { Text("Save") }
        }
    }
}