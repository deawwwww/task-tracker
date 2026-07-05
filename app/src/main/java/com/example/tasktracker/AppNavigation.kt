package com.example.tasktracker




import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.tasktracker.data.HabitRepository
import com.example.tasktracker.ui.CreateHabitScreen
import com.example.tasktracker.ui.HabitListScreen
import com.example.tasktracker.ui.ProgressScreen

@Composable
fun AppNavigation(repository: HabitRepository) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                NavigationBarItem(
                    selected = currentRoute == "list_screen",
                    onClick = {
                        navController.navigate("list_screen") {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Задачи") },
                    label = { Text("Задачи") }
                )
                NavigationBarItem(
                    selected = currentRoute == "create_screen",
                    onClick = {
                        navController.navigate("create_screen") {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(Icons.Default.AddCircle, contentDescription = "Создать") },
                    label = { Text("Создать") }
                )
                NavigationBarItem(
                    selected = currentRoute == "progress_screen",
                    onClick = {
                        navController.navigate("progress_screen") {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Прогресс") },
                    label = { Text("Прогресс") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "list_screen",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("list_screen") {
                HabitListScreen(repository = repository)
            }
            composable("create_screen") {
                CreateHabitScreen(
                    onBackClick = { navController.navigate("list_screen") {
                        popUpTo(navController.graph.findStartDestination().id)
                        launchSingleTop = true
                    } }
                )
            }
            composable("progress_screen") {
                ProgressScreen(
                    repository = repository,
                    onBackClick = { navController.navigate("list_screen") {
                        popUpTo(navController.graph.findStartDestination().id)
                        launchSingleTop = true
                    } }
                )
            }
        }
    }
}