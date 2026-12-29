package com.devmind.app.data.repository

import com.devmind.app.data.local.ProjectDao
import com.devmind.app.data.local.ProjectEntity
import com.devmind.app.data.model.Project
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

interface ProjectRepository {
    fun observeAll(): Flow<List<Project>>
    suspend fun get(id: String): Project?
    suspend fun create(name: String, description: String, targetType: String): Project
    suspend fun update(project: Project)
    suspend fun archive(id: String)
}

@Singleton
class ProjectRepositoryImpl @Inject constructor(
    private val dao: ProjectDao,
) : ProjectRepository {
    override fun observeAll(): Flow<List<Project>> =
        dao.observeAll().map { list -> list.map { it.toDomain() } }

    override suspend fun get(id: String): Project? = dao.get(id)?.toDomain()

    override suspend fun create(name: String, description: String, targetType: String): Project {
        val now = System.currentTimeMillis()
        val p = Project(
            id = UUID.randomUUID().toString(),
            name = name,
            description = description,
            targetType = targetType,
            createdAt = now,
            updatedAt = now,
        )
        dao.insert(p.toEntity())
        return p
    }

    override suspend fun update(project: Project) {
        dao.update(project.toEntity())
    }

    override suspend fun archive(id: String) {
        dao.get(id)?.let { dao.update(it.copy(status = "archived", updatedAt = System.currentTimeMillis())) }
    }

    private fun ProjectEntity.toDomain() = Project(id, name, description, targetType, status, defaultBranch, createdAt, updatedAt)
    private fun Project.toEntity() = ProjectEntity(id, name, description, targetType, status, defaultBranch, createdAt, updatedAt)
}