package com.devmind.app.ui.screens.preview

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PreviewViewModel @Inject constructor(savedStateHandle: SavedStateHandle) : ViewModel() {
    val projectId: String = savedStateHandle.get<String>("projectId") ?: ""
    private val _status = MutableStateFlow("stopped")
    val status: StateFlow<String> = _status
    private val _url = MutableStateFlow("")
    val url: StateFlow<String> = _url

    fun start() {
        viewModelScope.launch {
            _status.value = "starting"
            delay(1000)
            _status.value = "ready"
            _url.value = "http://localhost:8080"
        }
    }
    fun stop() {
        _status.value = "stopped"
        _url.value = ""
    }
}