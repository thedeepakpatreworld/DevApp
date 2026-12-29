package com.devmind.app.data.repository

import com.devmind.app.data.model.FileNode
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FileRepository @Inject constructor() {
    fun tree(projectId: String): FileNode = FileNode(
        name = "root", path = "", isDirectory = true, children = listOf(
            FileNode("app", "app", true, children = listOf(
                FileNode("src", "app/src", true, children = listOf(
                    FileNode("main", "app/src/main", true, children = listOf(
                        FileNode("kotlin", "app/src/main/kotlin", true, children = listOf(
                            FileNode("MainActivity.kt", "app/src/main/kotlin/MainActivity.kt", false, 1200),
                            FileNode("DevMindApp.kt", "app/src/main/kotlin/DevMindApp.kt", false, 300),
                        )),
                        FileNode("res", "app/src/main/res", true, children = listOf(
                            FileNode("strings.xml", "app/src/main/res/values/strings.xml", false, 200),
                        )),
                    )),
                )),
                FileNode("build.gradle.kts", "app/build.gradle.kts", false, 800),
            )),
            FileNode("README.md", "README.md", false, 400),
            FileNode(".gitignore", ".gitignore", false, 120),
        )
    )

    fun content(path: String): String = when {
        path.endsWith(".kt") -> "package com.devmind.app\n\nfun main() {\n    println(\"Hello\")\n}\n"
        path.endsWith(".xml") -> "<resources>\n    <string name=\"app_name\">DevMind</string>\n</resources>\n"
        path.endsWith(".md") -> "# DevMind AI\n\nA local-first AI coding platform.\n"
        else -> "// File content for $path"
    }
}