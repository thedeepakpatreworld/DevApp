package com.devmind.app.navigation

sealed class Route(val path: String) {
    data object Splash : Route("splash")
    data object Onboarding : Route("onboarding")
    data object Login : Route("login")
    data object Dashboard : Route("dashboard")
    data object Chat : Route("chat/{sessionId}") {
        fun create(sessionId: String = "new") = "chat/$sessionId"
    }
    data object NewProject : Route("new_project")
    data object Projects : Route("projects")
    data object Workspace : Route("workspace/{projectId}") {
        fun create(projectId: String) = "workspace/$projectId"
    }
    data object CodeViewer : Route("code/{projectId}/{path}") {
        fun create(projectId: String, path: String) = "code/$projectId/${path.replace("/", "%2F")}"
    }
    data object FileExplorer : Route("files/{projectId}") {
        fun create(projectId: String) = "files/$projectId"
    }
    data object Terminal : Route("terminal/{projectId}") {
        fun create(projectId: String) = "terminal/$projectId"
    }
    data object Preview : Route("preview/{projectId}") {
        fun create(projectId: String) = "preview/$projectId"
    }
    data object AgentActivity : Route("agents/{runId}") {
        fun create(runId: String) = "agents/$runId"
    }
    data object Skills : Route("skills")
    data object ModelSettings : Route("models")
    data object LocalNode : Route("local_node")
    data object CloudSettings : Route("cloud")
    data object ProjectHistory : Route("history/{projectId}") {
        fun create(projectId: String) = "history/$projectId"
    }
    data object Settings : Route("settings")
}