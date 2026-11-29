package com.proect.memorylabyrinth.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.proect.memorylabyrinth.feature.game.GameScreen
import com.proect.memorylabyrinth.feature.game.GameViewModel
import com.proect.memorylabyrinth.feature.menu.MenuScreen
import com.proect.memorylabyrinth.feature.menu.MenuViewModel
import com.proect.memorylabyrinth.feature.settings.SettingsScreen
import com.proect.memorylabyrinth.feature.settings.SettingsViewModel
import com.proect.memorylabyrinth.feature.stats.StatsScreen
import com.proect.memorylabyrinth.feature.stats.StatsViewModel
import com.proect.memorylabyrinth.feature.training.TrainingScreen
import com.proect.memorylabyrinth.feature.training.TrainingViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Destinations.MENU
) {
    NavHost(navController = navController, startDestination = startDestination) {

        composable(Destinations.MENU) {
            val vm: MenuViewModel = hiltViewModel()
            MenuScreen(
                viewModel = vm,
                onStartClassic = { navController.navigate(Destinations.gameRoute("classic")) },
                onStartTraining = { navController.navigate(Destinations.TRAINING) },
                onOpenStats = { navController.navigate(Destinations.STATS) },
                onOpenSettings = { navController.navigate(Destinations.SETTINGS) }
            )
        }

        composable(
            route = Destinations.GAME_ROUTE,
            arguments = listOf(
                navArgument(Destinations.GameArgs.MODE) { type = NavType.StringType },
                navArgument(Destinations.GameArgs.SHOW_MS) { type = NavType.LongType; defaultValue = -1L },
                navArgument(Destinations.GameArgs.PATH_LEN) { type = NavType.IntType; defaultValue = -1 }
            )
        ) { entry ->
            val mode = entry.arguments?.getString(Destinations.GameArgs.MODE) ?: "classic"
            val showMs = entry.arguments?.getLong(Destinations.GameArgs.SHOW_MS) ?: -1L
            val pathLen = entry.arguments?.getInt(Destinations.GameArgs.PATH_LEN) ?: -1

            val vm: GameViewModel = hiltViewModel()

            GameScreen(
                viewModel = vm,
                mode = mode,
                showPathMillisOverride = showMs.takeIf { it > 0 },
                pathLengthOverride = pathLen.takeIf { it > 0 },
                onBack = { navController.popBackStack() },
                onFinish = { navController.navigate(Destinations.STATS) }
            )
        }

        composable(Destinations.TRAINING) {
            val vm: TrainingViewModel = hiltViewModel()
            TrainingScreen(
                viewModel = vm,
                onBack = { navController.popBackStack() },
                onStart = { showMs, pathLen ->
                    navController.navigate(Destinations.gameRoute("training", showMs = showMs, pathLen = pathLen))
                }
            )
        }

        composable(Destinations.STATS) {
            val vm: StatsViewModel = hiltViewModel()
            StatsScreen(viewModel = vm, onBack = { navController.popBackStack() })
        }

        composable(Destinations.SETTINGS) {
            val vm: SettingsViewModel = hiltViewModel()
            SettingsScreen(viewModel = vm, onBack = { navController.popBackStack() })
        }
    }
}