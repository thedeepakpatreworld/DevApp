package com.devmind.app.data.model

data class Project(
    val id: String,
    val name: String,
    val description: String,
    val targetType: String,
    val status: String = "active",
    val defaultBranch: String = "main",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
)