package com.devmind.app.data.model

data class NodeInfo(
    val id: String,
    val name: String,
    val platform: String,
    val online: Boolean,
    val capabilities: List<String>,
    val ollamaReachable: Boolean,
    val modelsCount: Int,
)