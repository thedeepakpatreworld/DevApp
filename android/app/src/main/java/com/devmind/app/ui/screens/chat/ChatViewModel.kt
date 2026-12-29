package com.devmind.app.ui.screens.chat

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devmind.app.data.model.ChatMessage
import com.devmind.app.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repo: ChatRepository,
) : ViewModel() {
    val sessionId: String = savedStateHandle.get<String>("sessionId") ?: "new"
    val actualSessionId: String = if (sessionId == "new") repo.newSession() else sessionId

    val messages: StateFlow<List<ChatMessage>> = repo.messages(actualSessionId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _input = kotlinx.coroutines.flow.MutableStateFlow("")
    val input = _input

    private val _sending = kotlinx.coroutines.flow.MutableStateFlow(false)
    val sending = _sending

    private var sendJob: Job? = null

    fun setInput(v: String) { _input.value = v }

    fun send() {
        val text = _input.value.trim()
        if (text.isEmpty() || _sending.value) return
        _input.value = ""
        _sending.value = true
        sendJob = viewModelScope.launch {
            repo.send(actualSessionId, text)
            _sending.value = false
        }
    }

    fun stop() {
        sendJob?.cancel()
        sendJob = null
        _sending.value = false
    }
}