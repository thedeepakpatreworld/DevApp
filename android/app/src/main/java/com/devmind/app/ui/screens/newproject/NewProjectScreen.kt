package com.devmind.app.ui.screens.newproject

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.navigation.Route
import com.devmind.app.ui.theme.TextPrimary
import com.devmind.app.ui.theme.TextSecondary

@Composable
fun NewProjectScreen(nav: NavController, vm: NewProjectViewModel = hiltViewModel()) {
    val name by vm.name.collectAsState()
    val desc by vm.description.collectAsState()
    val targetType by vm.targetType.collectAsState()
    val loading by vm.loading.collectAsState()
    val created by vm.created.collectAsState()
    val error by vm.error.collectAsState()
    LaunchedEffect(created) { created?.let { nav.navigate(Route.Workspace.create(it.id)) { popUpTo(Route.NewProject.path) { inclusive = true } } } }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("New Project", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        OutlinedTextField(value = name, onValueChange = vm::setName, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = desc, onValueChange = vm::setDescription, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = targetType, onValueChange = vm::setTargetType, label = { Text("Target type (android_native, web_app, ...)") }, modifier = Modifier.fillMaxWidth())
        if (error != null) Text(error!!, color = com.devmind.app.ui.theme.ErrorRed)
        Button(onClick = { vm.create() }, enabled = !loading, modifier = Modifier.fillMaxWidth()) {
            if (loading) CircularProgressIndicator() else Text("Create project")
        }
        Text("Creates a workspace and initial commit.", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
    }
}