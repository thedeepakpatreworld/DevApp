package com.devmind.app.ui.screens.localnode

import androidx.lifecycle.ViewModel
import com.devmind.app.data.model.NodeInfo
import com.devmind.app.data.repository.NodeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class LocalNodeViewModel @Inject constructor(repo: NodeRepository) : ViewModel() {
    private val _node = MutableStateFlow(repo.current())
    val node: StateFlow<NodeInfo> = _node.asStateFlow()
    private val _connecting = MutableStateFlow(false)
    val connecting: StateFlow<Boolean> = _connecting.asStateFlow()

    fun reconnect() {
        _connecting.value = true
        _connecting.value = false
    }
}