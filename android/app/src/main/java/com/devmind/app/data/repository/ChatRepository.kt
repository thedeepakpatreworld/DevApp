package com.devmind.app.data.repository

import com.devmind.app.data.model.ChatMessage
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor() {
    private val store = MutableStateFlow<Map<String, List<ChatMessage>>>(emptyMap())

    fun messages(sessionId: String): Flow<List<ChatMessage>> =
        store.map { it[sessionId].orEmpty() }

    suspend fun send(sessionId: String, content: String): String {
        val userMsg = ChatMessage(id = UUID.randomUUID().toString(), sessionId = sessionId, role = "user", content = content)
        append(sessionId, userMsg)
        // Simulate streaming assistant reply
        delay(400)
        val reply = generateReply(content)
        val assistantId = UUID.randomUUID().toString()
        append(sessionId, ChatMessage(id = assistantId, sessionId = sessionId, role = "assistant", content = "", streaming = true))
        // stream chunks
        val chunks = reply.chunked(12)
        var acc = ""
        for (c in chunks) {
            delay(60)
            acc += c
            updateMessage(sessionId, assistantId) { it.copy(content = acc, streaming = true) }
        }
        updateMessage(sessionId, assistantId) { it.copy(content = reply, streaming = false) }
        return assistantId
    }

    private fun append(sessionId: String, msg: ChatMessage) {
        store.value = store.value.toMutableMap().also { m ->
            m[sessionId] = (m[sessionId].orEmpty() + msg)
        }
    }

    private fun updateMessage(sessionId: String, id: String, transform: (ChatMessage) -> ChatMessage) {
        store.value = store.value.toMutableMap().also { m ->
            m[sessionId] = m[sessionId].orEmpty().map { if (it.id == id) transform(it) else it }
        }
    }

    private fun generateReply(content: String): String {
        return buildString {
            append("I'll help with that. Here's a plan:\n\n")
            append("1. Inspect the project structure.\n")
            append("2. Implement the requested change.\n")
            append("3. Run tests and verify.\n\n")
            append("```kotlin\nfun example() {\n    println(\"Hello, DevMind\")\n}\n```\n\n")
            append("Let me know if you want me to proceed.")
        }
    }

    fun newSession(): String = UUID.randomUUID().toString()
}