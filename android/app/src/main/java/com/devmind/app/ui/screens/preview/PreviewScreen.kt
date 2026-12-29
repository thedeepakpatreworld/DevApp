package com.devmind.app.ui.screens.preview

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.ui.theme.TextPrimary
import com.devmind.app.ui.theme.TextSecondary

@Composable
fun PreviewScreen(nav: NavController, projectId: String, vm: PreviewViewModel = hiltViewModel()) {
    val status by vm.status.collectAsState()
    val url by vm.url.collectAsState()
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text("Live Preview", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        Text("Status: $status", color = TextSecondary)
        if (url.isNotEmpty()) Text("URL: $url", color = TextSecondary)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)) {
            Button(onClick = { vm.start() }, enabled = status != "ready" && status != "starting") { Text("Start") }
            Button(onClick = { vm.stop() }, enabled = status == "ready") { Text("Stop") }
        }
        Spacer(Modifier.height(12.dp))
        if (status == "ready") {
            AndroidView(factory = { context ->
                WebView(context).apply {
                    webViewClient = WebViewClient()
                    loadUrl("https://example.com")
                }
            }, modifier = Modifier.fillMaxSize())
        }
    }
}