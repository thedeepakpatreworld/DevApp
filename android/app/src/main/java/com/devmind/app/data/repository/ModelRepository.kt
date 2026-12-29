package com.devmind.app.data.repository

import com.devmind.app.data.model.ModelInfo
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ModelRepository @Inject constructor() {
    fun all(): List<ModelInfo> = listOf(
        ModelInfo("qwen2.5-coder:7b", "Qwen2.5 Coder 7B", "PC Ollama", true, true, 32768, listOf("chat", "tools")),
        ModelInfo("qwen2.5-coder:14b", "Qwen2.5 Coder 14B", "PC Ollama", true, true, 32768, listOf("chat", "tools")),
        ModelInfo("nomic-embed-text", "Nomic Embed Text", "PC Ollama", true, true, 8192, listOf("embedding")),
        ModelInfo("llama3.2:3b", "Llama 3.2 3B", "Cloud", false, false, 8192, listOf("chat")),
    )

    fun routingPolicy() = mapOf(
        "prefer_local" to true,
        "local_only" to false,
        "allow_paid" to false,
        "max_cost_per_run_usd" to 0.0,
    )
}