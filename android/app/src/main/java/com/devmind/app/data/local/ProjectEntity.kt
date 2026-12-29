package com.devmind.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val targetType: String,
    val status: String,
    val defaultBranch: String,
    val createdAt: Long,
    val updatedAt: Long,
)