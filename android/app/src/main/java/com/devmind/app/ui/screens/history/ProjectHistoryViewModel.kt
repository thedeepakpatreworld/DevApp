package com.devmind.app.ui.screens.history

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.devmind.app.data.model.HistoryEntry
import com.devmind.app.data.repository.HistoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProjectHistoryViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    repo: HistoryRepository,
) : ViewModel() {
    val projectId: String = savedStateHandle.get<String>("projectId") ?: ""
    val entries: List<HistoryEntry> = repo.entries(projectId)
}