package com.devmind.app.ui.screens.newproject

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
class NewProjectViewModel @Inject constructor(
    private val repo: ProjectRepository,
) : ViewModel() {
    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name
    private val _description = MutableStateFlow("")
    val description: StateFlow<String> = _description
    private val _targetType = MutableStateFlow("android_native")
    val targetType: StateFlow<String> = _targetType
    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading
    private val _created = MutableStateFlow<Project?>(null)
    val created: StateFlow<Project?> = _created
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun setName(v: String) { _name.value = v }
    fun setDescription(v: String) { _description.value = v }
    fun setTargetType(v: String) { _targetType.value = v }

    fun create() {
        if (_name.value.isBlank()) { _error.value = "Name is required."; return }
        _loading.value = true
        _error.value = null
        viewModelScope.launch {
            try {
                val p = repo.create(_name.value.trim(), _description.value.trim(), _targetType.value)
                _created.value = p
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to create project."
            } finally {
                _loading.value = false
            }
        }
    }
}