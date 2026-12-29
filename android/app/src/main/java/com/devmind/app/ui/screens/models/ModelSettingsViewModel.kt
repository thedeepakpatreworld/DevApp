package com.devmind.app.ui.screens.models

import androidx.lifecycle.ViewModel
import com.devmind.app.data.model.ModelInfo
import com.devmind.app.data.repository.ModelRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ModelSettingsViewModel @Inject constructor(repo: ModelRepository) : ViewModel() {
    val models: List<ModelInfo> = repo.all()
    val policy: Map<String, Any> = repo.routingPolicy()
}