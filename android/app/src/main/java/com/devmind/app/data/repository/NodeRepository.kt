package com.devmind.app.data.repository

import com.devmind.app.data.model.NodeInfo
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NodeRepository @Inject constructor() {
    fun current(): NodeInfo = NodeInfo(
        id = "node-1",
        name = "Studio PC",
        platform = "linux-x86_64",
        online = true,
        capabilities = listOf("android_native", "web_app", "game_2d"),
        ollamaReachable = true,
        modelsCount = 3,
    )
}