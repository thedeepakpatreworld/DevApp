package com.devmind.app.ui.screens.agentactivity

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.devmind.app.data.model.AgentStep
import com.devmind.app.data.repository.AgentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AgentActivityViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    agentRepo: AgentRepository,
) : ViewModel() {
    val runId: String = savedStateHandle.get<String>("runId") ?: ""
    val steps: List<AgentStep> = agentRepo.steps(runId)
}