package com.matchmaker.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.matchmaker.app.ui.screens.HomeScreen
import com.matchmaker.app.ui.screens.OutfitsScreen
import com.matchmaker.app.ui.screens.PlannerScreen
import com.matchmaker.app.ui.screens.RulesScreen
import com.matchmaker.app.ui.screens.SettingsScreen
import com.matchmaker.app.ui.screens.WardrobeScreen
import com.matchmaker.shared.data.repository.MatchMakerRepository
import com.matchmaker.shared.presentation.viewmodel.HomeViewModel
import com.matchmaker.shared.presentation.viewmodel.OutfitsViewModel
import com.matchmaker.shared.presentation.viewmodel.PlannerViewModel
import com.matchmaker.shared.presentation.viewmodel.RulesViewModel
import com.matchmaker.shared.presentation.viewmodel.SettingsViewModel
import com.matchmaker.shared.presentation.viewmodel.WardrobeViewModel

private enum class AppRoute(val route: String, val label: String, val icon: ImageVector) {
    HOME("home", "Match", Icons.Default.Shuffle),
    WARDROBE("wardrobe", "Wardrobe", Icons.Default.Checkroom),
    OUTFITS("outfits", "Outfits", Icons.Default.Style),
    PLANNER("planner", "Planner", Icons.Default.CalendarMonth),
    RULES("rules", "Rules", Icons.Default.Palette),
    SETTINGS("settings", "Settings", Icons.Default.Settings)
}

@Composable
fun AppNavHost(repository: MatchMakerRepository) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val homeVm = remember { HomeViewModel(repository) }
    val wardrobeVm = remember { WardrobeViewModel(repository) }
    val outfitsVm = remember { OutfitsViewModel(repository) }
    val plannerVm = remember { PlannerViewModel(repository) }
    val rulesVm = remember { RulesViewModel() }
    val settingsVm = remember { SettingsViewModel(repository) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                AppRoute.entries.forEach { dest ->
                    NavigationBarItem(
                        selected = currentRoute == dest.route,
                        onClick = {
                            navController.navigate(dest.route) {
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(dest.icon, contentDescription = dest.label) },
                        label = { Text(dest.label, maxLines = 1) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = AppRoute.HOME.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(AppRoute.HOME.route) { HomeScreen(homeVm) }
            composable(AppRoute.WARDROBE.route) { WardrobeScreen(wardrobeVm) }
            composable(AppRoute.OUTFITS.route) { OutfitsScreen(outfitsVm) }
            composable(AppRoute.PLANNER.route) { PlannerScreen(plannerVm) }
            composable(AppRoute.RULES.route) { RulesScreen(rulesVm) }
            composable(AppRoute.SETTINGS.route) { SettingsScreen(settingsVm) }
        }
    }
}
