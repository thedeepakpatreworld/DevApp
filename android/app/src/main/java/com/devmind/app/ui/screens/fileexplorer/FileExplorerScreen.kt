package com.devmind.app.ui.screens.fileexplorer

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.navigation.Route
import com.devmind.app.ui.theme.TextPrimary
import com.devmind.app.ui.theme.TextSecondary

@Composable
fun FileExplorerScreen(nav: NavController, projectId: String, vm: FileExplorerViewModel = hiltViewModel()) {
    val items = vm.flatten(vm.root)
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text("File Explorer", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        Spacer(Modifier.height(8.dp))
        LazyColumn {
            items(items) { (node, depth) ->
                Row(Modifier
                    .fillMaxWidth()
                    .padding(start = (depth * 16).dp, top = 4.dp, bottom = 4.dp)
                    .clickable {
                        if (!node.isDirectory) nav.navigate(Route.CodeViewer.create(projectId, node.path))
                    }) {
                    Text(if (node.isDirectory) "📁" else "📄", modifier = Modifier.width(24.dp))
                    Text(node.name, color = if (node.isDirectory) TextPrimary else TextSecondary)
                }
            }
        }
    }
}