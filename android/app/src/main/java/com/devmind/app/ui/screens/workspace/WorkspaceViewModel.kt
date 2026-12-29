package com.devmind.app.ui.screens.workspace

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devmind.app.data.model.Project
import com.devmind.app.data.repository.ProjectRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WorkspaceViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repo: ProjectRepository,
) : ViewModel() {
    val projectId: String = savedStateHandle.get<String>("projectId") ?: ""
    private val _project = MutableStateFlow<Project?>(null)
    val project: StateFlow<Project?> = _project
    init {
        viewModelScope.launch { _project.value = repo.get(projectId) }
    }
}