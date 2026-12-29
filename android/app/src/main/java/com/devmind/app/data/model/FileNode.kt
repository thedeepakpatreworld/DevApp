package com.devmind.app.data.model

data class FileNode(
    val name: String,
    val path: String,
    val isDirectory: Boolean,
    val size: Long = 0L,
    val children: List<FileNode> = emptyList(),
)