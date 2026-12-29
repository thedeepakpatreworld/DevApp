package com.devmind.app.ui.screens.codeviewer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
fun CodeViewerScreen(nav: NavController, projectId: String, path: String, vm: CodeViewerViewModel = hiltViewModel()) {
    val content by vm.content.collectAsState()
    val editing by vm.editing.collectAsState()
    val saved by vm.saved.collectAsState()
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text(vm.decoded(), style = MaterialTheme.typography.titleMedium, color = TextPrimary)
        Spacer(Modifier.height(8.dp))
        if (editing) {
            OutlinedTextField(
                value = content, onValueChange = vm::setContent,
                modifier = Modifier.weight(1f).fillMaxWidth(),
                textStyle = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace, color = TextPrimary)
            )
        } else {
            Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).background(CodeBg).padding(8.dp)) {
                Text(content, color = TextPrimary, fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.bodySmall)
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)) {
            Button(onClick = { vm.toggleEdit() }) { Text(if (editing) "Cancel" else "Edit") }
            if (editing) Button(onClick = { vm.save() }) { Text("Save") }
            if (saved) Text("Saved", color = com.devmind.app.ui.theme.SuccessGreen)
        }
    }
}