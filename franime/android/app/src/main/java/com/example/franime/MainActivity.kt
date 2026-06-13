package com.example.franime

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.franime.ui.screens.Screen
import com.example.franime.ui.screens.browse.BrowseScreen
import com.example.franime.ui.screens.detail.DetailScreen
import com.example.franime.ui.screens.home.HomeScreen
import com.example.franime.ui.screens.player.PlayerScreen
import com.example.franime.ui.screens.settings.SettingsScreen
import com.example.franime.ui.theme.FrAnimeTheme
import com.example.franime.ui.theme.Primary
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FrAnimeTheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()
    val items = listOf(
        NavigationItem("Accueil", Screen.Home.route, Icons.Default.Home),
        NavigationItem("Catalogue", Screen.Browse.route, Icons.Default.Search),
        NavigationItem("Téléchargements", Screen.Downloads.route, Icons.Default.Download),
        NavigationItem("Bibliothèque", Screen.Library.route, Icons.Default.LibraryBooks)
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = null) },
                        label = { Text(item.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Primary,
                            selectedTextColor = Primary
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController, startDestination = Screen.Home.route, Modifier.padding(innerPadding)) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onAnimeClick = { slug -> navController.navigate(Screen.AnimeDetail.createRoute(slug)) },
                    onSearchClick = { navController.navigate(Screen.Browse.route) }
                )
            }
            composable(Screen.Browse.route) {
                BrowseScreen(
                    onAnimeClick = { slug -> navController.navigate(Screen.AnimeDetail.createRoute(slug)) }
                )
            }
            composable(Screen.Downloads.route) {
                Text("Downloads Screen Placeholder", Modifier.padding(16.dp))
            }
            composable(Screen.Library.route) {
                Text("Library Screen Placeholder", Modifier.padding(16.dp))
            }
            composable(
                route = Screen.AnimeDetail.route,
                arguments = listOf(navArgument("slug") { type = NavType.StringType })
            ) {
                DetailScreen(
                    onBackClick = { navController.popBackStack() },
                    onEpisodeClick = { slug, s, ep, lang ->
                        navController.navigate(Screen.Player.createRoute(slug, s, ep, lang))
                    },
                    onDownloadEpisode = { _, _, _, _ -> /* TODO */ }
                )
            }
            composable(
                route = Screen.Player.route,
                arguments = listOf(
                    navArgument("slug") { type = NavType.StringType },
                    navArgument("season") { type = NavType.IntType },
                    navArgument("episode") { type = NavType.IntType },
                    navArgument("lang") { type = NavType.StringType }
                )
            ) {
                PlayerScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}

data class NavigationItem(val title: String, val route: String, val icon: ImageVector)
