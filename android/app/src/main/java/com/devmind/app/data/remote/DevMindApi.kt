package com.devmind.app.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable

@Serializable
data class BackendProject(
    val id: Int,
    val name: String,
    val root_path: String,
)

@Serializable
data class CreateProjectRequest(
    val name: String,
    val root_path: String,
)

class DevMindApi(baseUrl: String) {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json()
        }
    }
    private val base = baseUrl.trimEnd('/')

    suspend fun health(): String =
        client.get("$base/health").body<Map<String, String>>()["status"] ?: "unknown"

    suspend fun listProjects(): List<BackendProject> =
        client.get("$base/projects").body()

    suspend fun createProject(name: String, rootPath: String): BackendProject =
        client.post("$base/projects") {
            contentType(ContentType.Application.Json)
            setBody(CreateProjectRequest(name, rootPath))
        }.body()
}