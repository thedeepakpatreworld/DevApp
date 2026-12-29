package com.devmind.app.ui.screens.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.data.model.ChatMessage
import com.devmind.app.navigation.Route
import com.devmind.app.ui.theme.CodeBg
import com.devmind.app.ui.theme.SurfaceCard
import com.devmind.app.ui.theme.TextPrimary
import com.devmind.app.ui.theme.TextSecondary

@Composable
fun ChatScreen(nav: NavController, sessionId: String, vm: ChatViewModel = hiltViewModel()) {
    val messages by vm.messages.collectAsState()
    val input by vm.input.collectAsState()
    val sending by vm.sending.collectAsState()
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("AI Chat", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
            TextButton(onClick = { nav.navigate(Route.Chat.create()) }) { Text("New conversation") }
        }
        LazyColumn(Modifier.weight(1f).padding(horizontal = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(messages) { m -> MessageBubble(m) }
            if (sending) {
                item { Text("Agent is working... (streaming)", color = TextSecondary, style = MaterialTheme.typography.bodySmall) }
            }
        }
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = input, onValueChange = vm::setInput,
                placeholder = { Text("Message DevMind...") },
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.size(8.dp))
            if (sending) {
                IconButton(onClick = { vm.stop() }) {
                    Icon(Icons.Filled.Stop, contentDescription = "Stop", tint = com.devmind.app.ui.theme.ErrorRed)
                }
            } else {
                IconButton(onClick = { vm.send() }) {
                    Icon(Icons.Filled.Send, contentDescription = "Send", tint = com.devmind.app.ui.theme.Primary)
                }
            }
        }
    }
}

@Composable
private fun MessageBubble(m: ChatMessage) {
    val isUser = m.role == "user"
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = if (isUser) com.devmind.app.ui.theme.Primary else SurfaceCard),
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Column(Modifier.padding(12.dp)) {
                MarkdownText(m.content, streaming = m.streaming)
            }
        }
    }
}

@Composable
fun MarkdownText(text: String, streaming: Boolean = false) {
    val clipboard = LocalClipboardManager.current
    val parts = text.split("```")
    Column {
        parts.forEachIndexed { index, part ->
            if (index % 2 == 1) {
                val code = part.lines().drop(1).joinToString("\n")
                Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(CodeBg).padding(8.dp)) {
                    Column {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            IconButton(onClick = { clipboard.setText(AnnotatedString(code)) }, modifier = Modifier.size(24.dp)) {
                                Icon(Icons.Filled.ContentCopy, contentDescription = "Copy", tint = TextSecondary, modifier = Modifier.size(16.dp))
                            }
                        }
                        Text(code, color = TextPrimary, fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.bodySmall)
                    }
                }
                Spacer(Modifier.height(4.dp))
            } else {
                Text(part, color = TextPrimary, style = MaterialTheme.typography.bodyMedium)
            }
        }
        if (streaming) Text("...", color = TextSecondary)
    }
}