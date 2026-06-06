package com.example.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.MainViewModel
import com.example.ui.components.BottomNavBar
import com.example.ui.screens.AITutorScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.CourseDetailScreen
import com.example.ui.screens.VisualizerScreen
import com.example.ui.screens.LeaderboardScreen

@Composable
fun AppNavigation(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in listOf("home", "learn", "ai_tutor", "profile")

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(currentRoute = currentRoute, onNavigate = {
                    navController.navigate(it) {
                        popUpTo("home") { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                })
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                val user by viewModel.user.collectAsStateWithLifecycle()
                val enrolledCourses by viewModel.enrolledCourses.collectAsStateWithLifecycle()
                val allCourses by viewModel.allCourses.collectAsStateWithLifecycle()
                
                HomeScreen(
                    user = user,
                    enrolledCourses = enrolledCourses,
                    allCourses = allCourses,
                    onNavigateToCourse = { navController.navigate("course_detail/$it") },
                    onNavigateToVisualizer = { navController.navigate("visualizer") },
                    onNavigateToTutor = { navController.navigate("ai_tutor") },
                    onNavigateToLeaderboard = { navController.navigate("leaderboard") }
                )
            }
            composable("learn") {
                val allCourses by viewModel.allCourses.collectAsStateWithLifecycle()
                LearnScreen(
                    courses = allCourses,
                    onNavigateToCourse = { navController.navigate("course_detail/$it") }
                )
            }
            composable("ai_tutor") {
                val chatHistory by viewModel.chatHistory.collectAsStateWithLifecycle()
                val isAiThinking by viewModel.isAiThinking.collectAsStateWithLifecycle()
                AITutorScreen(
                    chatHistory = chatHistory,
                    isThinking = isAiThinking,
                    onSendMessage = { viewModel.sendMessageToAI(it) }
                )
            }
            composable("profile") {
                val user by viewModel.user.collectAsStateWithLifecycle()
                ProfileScreen(user = user)
            }
            composable("course_detail/{courseId}") { backStackEntry ->
                val courseId = backStackEntry.arguments?.getString("courseId")
                val allCourses by viewModel.allCourses.collectAsStateWithLifecycle()
                val course = allCourses.find { it.id == courseId }
                CourseDetailScreen(course = course, onBack = { navController.popBackStack() })
            }
            composable("visualizer") {
                VisualizerScreen(onBack = { navController.popBackStack() })
            }
            composable("leaderboard") {
                LeaderboardScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
