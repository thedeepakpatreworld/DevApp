package com.devmind.app.ui.screens.terminal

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
class TerminalViewModel @Inject constructor(savedStateHandle: SavedStateHandle) : ViewModel() {
    val projectId: String = savedStateHandle.get<String>("projectId") ?: ""
    private val _logs = MutableStateFlow(listOf("$ gradle assembleDebug", "BUILD SUCCESSFUL"))
    val logs: StateFlow<List<String>> = _logs
    private val _command = MutableStateFlow("")
    val command: StateFlow<String> = _command
    private val _running = MutableStateFlow(false)
    val running: StateFlow<Boolean> = _running

    fun setCommand(v: String) { _command.value = v }
    fun run() {
        val cmd = _command.value.trim()
        if (cmd.isEmpty() || _running.value) return
        _running.value = true
        _logs.value = _logs.value + "$ $cmd"
        viewModelScope.launch {
            delay(800)
            _logs.value = _logs.value + "executed: $cmd"
            _logs.value = _logs.value + "exit code: 0"
            _running.value = false
            _command.value = ""
        }
    }
    fun clear() { _logs.value = emptyList() }
}