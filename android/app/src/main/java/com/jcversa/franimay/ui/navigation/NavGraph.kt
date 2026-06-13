package com.jcversa.franimay.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.jcversa.franimay.ui.screens.browse.BrowseScreen
import com.jcversa.franimay.ui.screens.detail.DetailScreen
import com.jcversa.franimay.ui.screens.downloads.DownloadsScreen
import com.jcversa.franimay.ui.screens.home.HomeScreen
import com.jcversa.franimay.ui.screens.library.LibraryScreen
import com.jcversa.franimay.ui.screens.player.PlayerScreen
import com.jcversa.franimay.ui.theme.PrimaryRed

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination

            val items = listOf(
                Triple(Screen.Home, "Accueil", Icons.Default.Home),
                Triple(Screen.Browse, "Catalogue", Icons.Default.Search),
                Triple(Screen.Downloads, "Downloads", Icons.Default.Download),
                Triple(Screen.Library, "Librairie", Icons.Default.LibraryBooks),
            )

            if (currentDestination?.route in items.map { it.first.route }) {
                NavigationBar(containerColor = Color.Black) {
                    items.forEach { (screen, label, icon) ->
                        NavigationBarItem(
                            icon = { Icon(icon, contentDescription = null) },
                            label = { Text(label) },
                            selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = PrimaryRed,
                                selectedTextColor = PrimaryRed,
                                unselectedIconColor = Color.Gray,
                                unselectedTextColor = Color.Gray,
                                indicatorColor = Color.Transparent
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController, startDestination = Screen.Home.route, modifier = Modifier.padding(innerPadding)) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onAnimeClick = { slug -> navController.navigate(Screen.Detail.createRoute(slug)) },
                    onSearchClick = { navController.navigate(Screen.Browse.route) }
                )
            }
            composable(Screen.Browse.route) {
                BrowseScreen(
                    onAnimeClick = { slug -> navController.navigate(Screen.Detail.createRoute(slug)) }
                )
            }
            composable(
                route = Screen.Detail.route,
                arguments = listOf(navArgument("slug") { type = NavType.StringType })
            ) { backStackEntry ->
                val slug = backStackEntry.arguments?.getString("slug") ?: ""
                DetailScreen(
                    slug = slug,
                    onBackClick = { navController.popBackStack() },
                    onPlayClick = { url -> navController.navigate(Screen.Player.createRoute(url)) }
                )
            }
            composable(
                route = Screen.Player.route,
                arguments = listOf(navArgument("url") { type = NavType.StringType })
            ) { backStackEntry ->
                val url = backStackEntry.arguments?.getString("url") ?: ""
                PlayerScreen(url = url, onBack = { navController.popBackStack() })
            }
            composable(Screen.Downloads.route) { DownloadsScreen() }
            composable(Screen.Library.route) { LibraryScreen() }
        }
    }
}
