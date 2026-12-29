package com.devmind.app.data.model

data class HistoryEntry(
    val id: String,
    val projectId: String,
    val sha: String,
    val message: String,
    val committedAt: Long,
)