package com.example.keuanganku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.keuanganku.navigation.AppNavigation
import com.example.keuanganku.navigation.Screen
import com.example.keuanganku.ui.theme.KeuangankuTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KeuangankuTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                val bottomBarItems = listOf(
                    Screen.Settings,
                    Screen.Add,
                    Screen.Home
                )

                val currentScreen = bottomBarItems.find { it.route == currentDestination?.route }

                Scaffold(
                    topBar = {
                        if (currentDestination?.route == Screen.Home.route || currentDestination?.route == Screen.Settings.route) {
                            TopAppBar(
                                title = { Text(text = currentScreen?.title ?: "Keuanganku") },
                                colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    },
                    bottomBar = {
                        if (currentDestination?.route == Screen.Home.route || currentDestination?.route == Screen.Settings.route) {
                            NavigationBar {
                                bottomBarItems.forEach { screen ->
                                    if (screen.icon != null) {
                                        NavigationBarItem(
                                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                                            label = { Text(screen.title) },
                                            selected = currentDestination.hierarchy.any { it.route == screen.route },
                                            onClick = {
                                                navController.navigate(screen.route) {
                                                    popUpTo(navController.graph.findStartDestination().id) {
                                                        saveState = true
                                                    }
                                                    launchSingleTop = true
                                                    restoreState = true
                                                }
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    AppNavigation(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
