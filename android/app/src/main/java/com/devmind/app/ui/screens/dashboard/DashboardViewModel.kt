package com.devmind.app.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devmind.app.data.model.Project
import com.devmind.app.data.repository.ProjectRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    repo: ProjectRepository,
) : ViewModel() {
    val projects: StateFlow<List<Project>> = repo.observeAll()
        .map { it.filter { p -> p.status == "active" } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}