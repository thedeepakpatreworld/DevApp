package com.devmind.app.ui.screens.fileexplorer

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.devmind.app.data.model.FileNode
import com.devmind.app.data.repository.FileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class FileExplorerViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    files: FileRepository,
) : ViewModel() {
    val projectId: String = savedStateHandle.get<String>("projectId") ?: ""
    val root: FileNode = files.tree(projectId)

    fun flatten(node: FileNode, depth: Int = 0): List<Pair<FileNode, Int>> {
        val out = mutableListOf<Pair<FileNode, Int>>()
        out.add(node to depth)
        node.children.forEach { out.addAll(flatten(it, depth + 1)) }
        return out
    }
}