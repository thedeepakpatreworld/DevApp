package com.devmind.app.ui.screens.cloud

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class CloudSettingsViewModel @Inject constructor() : ViewModel() {
    private val _serverUrl = MutableStateFlow("https://api.devmind.ai")
    val serverUrl: StateFlow<String> = _serverUrl
    private val _status = MutableStateFlow("Not tested")
    val status: StateFlow<String> = _status
    fun setUrl(v: String) { _serverUrl.value = v }
    fun test() { _status.value = "OK (mock)" }
    fun save() { _status.value = "Saved" }
}