package com.devmind.app.ui.screens.login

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.devmind.app.navigation.Route
import com.devmind.app.ui.theme.TextPrimary
import com.devmind.app.ui.theme.TextSecondary

@Composable
fun LoginScreen(nav: NavController, vm: LoginViewModel = hiltViewModel()) {
    val email by vm.email.collectAsState()
    val password by vm.password.collectAsState()
    val loading by vm.loading.collectAsState()
    val error by vm.error.collectAsState()
    val loggedIn by vm.loggedIn.collectAsState()
    LaunchedEffect(loggedIn) { if (loggedIn) nav.navigate(Route.Dashboard.path) { popUpTo(Route.Login.path) { inclusive = true } } }
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Sign in", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(value = email, onValueChange = vm::setEmail, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = password, onValueChange = vm::setPassword, label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
        if (error != null) {
            Spacer(Modifier.height(8.dp))
            Text(error!!, color = com.devmind.app.ui.theme.ErrorRed)
        }
        Spacer(Modifier.height(20.dp))
        Button(onClick = { vm.login() }, enabled = !loading, modifier = Modifier.fillMaxWidth()) {
            if (loading) CircularProgressIndicator() else Text("Sign in")
        }
        Spacer(Modifier.height(8.dp))
        Text("No account? Register on your server.", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
    }
}