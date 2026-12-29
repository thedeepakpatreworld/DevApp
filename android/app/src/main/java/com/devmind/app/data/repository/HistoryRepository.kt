package com.devmind.app.data.repository

import com.devmind.app.data.model.HistoryEntry
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HistoryRepository @Inject constructor() {
    fun entries(projectId: String): List<HistoryEntry> = listOf(
        HistoryEntry("h1", projectId, "a1b2c3d", "chore: initialize project", System.currentTimeMillis() - 86400000),
        HistoryEntry("h2", projectId, "e4f5g6h", "feat: add habit model", System.currentTimeMillis() - 43200000),
        HistoryEntry("h3", projectId, "i7j8k9l", "feat: add edit screen", System.currentTimeMillis() - 3600000),
    )
}