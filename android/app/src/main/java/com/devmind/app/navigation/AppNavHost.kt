package com.devmind.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.devmind.app.ui.screens.agentactivity.AgentActivityScreen
import com.devmind.app.ui.screens.chat.ChatScreen
import com.devmind.app.ui.screens.cloud.CloudSettingsScreen
import com.devmind.app.ui.screens.codeviewer.CodeViewerScreen
import com.devmind.app.ui.screens.dashboard.DashboardScreen
import com.devmind.app.ui.screens.fileexplorer.FileExplorerScreen
import com.devmind.app.ui.screens.history.ProjectHistoryScreen
import com.devmind.app.ui.screens.localnode.LocalNodeScreen
import com.devmind.app.ui.screens.login.LoginScreen
import com.devmind.app.ui.screens.models.ModelSettingsScreen
import com.devmind.app.ui.screens.newproject.NewProjectScreen
import com.devmind.app.ui.screens.onboarding.OnboardingScreen
import com.devmind.app.ui.screens.preview.PreviewScreen
import com.devmind.app.ui.screens.projects.ProjectsScreen
import com.devmind.app.ui.screens.settings.SettingsScreen
import com.devmind.app.ui.screens.skills.SkillsScreen
import com.devmind.app.ui.screens.splash.SplashScreen
import com.devmind.app.ui.screens.terminal.TerminalScreen
import com.devmind.app.ui.screens.workspace.WorkspaceScreen

@Composable
fun AppNavHost() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Route.Splash.path) {
        composable(Route.Splash.path) { SplashScreen(nav) }
        composable(Route.Onboarding.path) { OnboardingScreen(nav) }
        composable(Route.Login.path) { LoginScreen(nav) }
        composable(Route.Dashboard.path) { DashboardScreen(nav) }
        composable(
            Route.Chat.path,
            arguments = listOf(navArgument("sessionId") { type = NavType.StringType })
        ) { ChatScreen(nav, it.arguments?.getString("sessionId") ?: "new") }
        composable(Route.NewProject.path) { NewProjectScreen(nav) }
        composable(Route.Projects.path) { ProjectsScreen(nav) }
        composable(
            Route.Workspace.path,
            arguments = listOf(navArgument("projectId") { type = NavType.StringType })
        ) { WorkspaceScreen(nav, it.arguments?.getString("projectId") ?: "") }
        composable(
            Route.CodeViewer.path,
            arguments = listOf(
                navArgument("projectId") { type = NavType.StringType },
                navArgument("path") { type = NavType.StringType }
            )
        ) { CodeViewerScreen(nav, it.arguments?.getString("projectId") ?: "", it.arguments?.getString("path") ?: "") }
        composable(
            Route.FileExplorer.path,
            arguments = listOf(navArgument("projectId") { type = NavType.StringType })
        ) { FileExplorerScreen(nav, it.arguments?.getString("projectId") ?: "") }
        composable(
            Route.Terminal.path,
            arguments = listOf(navArgument("projectId") { type = NavType.StringType })
        ) { TerminalScreen(nav, it.arguments?.getString("projectId") ?: "") }
        composable(
            Route.Preview.path,
            arguments = listOf(navArgument("projectId") { type = NavType.StringType })
        ) { PreviewScreen(nav, it.arguments?.getString("projectId") ?: "") }
        composable(
            Route.AgentActivity.path,
            arguments = listOf(navArgument("runId") { type = NavType.StringType })
        ) { AgentActivityScreen(nav, it.arguments?.getString("runId") ?: "") }
        composable(Route.Skills.path) { SkillsScreen(nav) }
        composable(Route.ModelSettings.path) { ModelSettingsScreen(nav) }
        composable(Route.LocalNode.path) { LocalNodeScreen(nav) }
        composable(Route.CloudSettings.path) { CloudSettingsScreen(nav) }
        composable(
            Route.ProjectHistory.path,
            arguments = listOf(navArgument("projectId") { type = NavType.StringType })
        ) { ProjectHistoryScreen(nav, it.arguments?.getString("projectId") ?: "") }
        composable(Route.Settings.path) { SettingsScreen(nav) }
    }
}