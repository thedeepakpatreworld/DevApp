package com.devmind.app.data.repository

import com.devmind.app.data.model.Skill
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SkillsRepository @Inject constructor() {
    fun all(): List<Skill> = listOf(
        Skill("s1", "Android Kotlin", "Build Android apps with Kotlin and Compose", "android"),
        Skill("s2", "Jetpack Compose", "Declarative UI toolkit for Android", "android"),
        Skill("s3", "Room Database", "Local persistence with Room", "android"),
        Skill("s4", "Hilt DI", "Dependency injection with Hilt", "android"),
        Skill("s5", "Ktor Client", "HTTP client for Android", "network"),
    )
}