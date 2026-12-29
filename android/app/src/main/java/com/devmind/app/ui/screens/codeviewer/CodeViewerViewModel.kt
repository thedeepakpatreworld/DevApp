package com.devmind.app.ui.screens.codeviewer

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.devmind.app.data.repository.FileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class CodeViewerViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val files: FileRepository,
) : ViewModel() {
    val projectId: String = savedStateHandle.get<String>("projectId") ?: ""
    val path: String = savedStateHandle.get<String>("path") ?: ""
    private val decodedPath = path.replace("%2F", "/")
    private val _content = MutableStateFlow(files.content(decodedPath))
    val content: StateFlow<String> = _content
    private val _editing = MutableStateFlow(false)
    val editing: StateFlow<Boolean> = _editing
    private val _saved = MutableStateFlow(false)
    val saved: StateFlow<Boolean> = _saved

    fun setContent(v: String) { _content.value = v }
    fun toggleEdit() { _editing.value = !_editing.value }
    fun save() { _saved.value = true; _editing.value = false }
    fun decoded() = decodedPath
}