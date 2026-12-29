package com.devmind.app.data.model

data class ModelInfo(
    val key: String,
    val displayName: String,
    val provider: String,
    val isLocal: Boolean,
    val available: Boolean,
    val contextWindow: Int,
    val capabilities: List<String>,
)