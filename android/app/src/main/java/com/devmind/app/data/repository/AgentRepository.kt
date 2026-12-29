package com.devmind.app.data.repository

import com.devmind.app.data.model.AgentStep
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AgentRepository @Inject constructor() {
    fun steps(runId: String): List<AgentStep> = listOf(
        AgentStep("s1", runId, 1, "planner", "succeeded", "Created task graph", 1200, 300),
        AgentStep("s2", runId, 2, "architect", "succeeded", "Designed module layout", 2400, 400),
        AgentStep("s3", runId, 3, "coder", "running", "Writing files", 5000, 800),
        AgentStep("s4", runId, 4, "reviewer", "queued", "", 0, 0),
        AgentStep("s5", runId, 5, "tester", "queued", "", 0, 0),
    )
}