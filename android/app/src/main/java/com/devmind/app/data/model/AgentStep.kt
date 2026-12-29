package com.devmind.app.data.model

data class AgentStep(
    val id: String,
    val runId: String,
    val seq: Int,
    val agent: String,
    val status: String, // queued, running, succeeded, failed
    val summary: String = "",
    val tokensIn: Int = 0,
    val tokensOut: Int = 0,
)