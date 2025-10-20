package com.example.keuanganku.navigation

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.keuanganku.screens.*

sealed class Screen(val route: String, val title: String, val icon: ImageVector?) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Add : Screen("add", "Tambah", Icons.Default.Add)
    object Settings : Screen("settings", "Settings", Icons.Default.Settings)
    object Detail : Screen("detail/{transactionId}", "Detail", null)
}

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onItemClick = { transaction ->
                    navController.navigate("detail/${transaction.id}")
                }
            )
        }

        composable(
            Screen.Add.route,
            enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }) },
            exitTransition = { slideOutHorizontally(targetOffsetX = { 1000 }) }
        ) {
            AddScreen(
                onAddTransaction = { newTransaction ->
                    sampleTransactions.value += newTransaction
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen()
        }

        composable(
            Screen.Detail.route,
            arguments = listOf(navArgument("transactionId") { type = NavType.LongType }),
            enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }) },
            exitTransition = { slideOutHorizontally(targetOffsetX = { 1000 }) }
        ) { backStackEntry ->
            val transactionId = backStackEntry.arguments?.getLong("transactionId")
            val transaction = sampleTransactions.value.find { it.id == transactionId }
            if (transaction != null) {
                DetailScreen(
                    transaction = transaction,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}