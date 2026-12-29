package com.devmind.app.data.model

data class ChatMessage(
    val id: String,
    val sessionId: String,
    val role: String, // user | assistant | system
    val content: String,
    val createdAt: Long = System.currentTimeMillis(),
    val streaming: Boolean = false,
)