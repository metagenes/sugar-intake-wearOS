package com.example.sugartracker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController
import com.example.sugartracker.presentation.screens.HistoryScreen
import com.example.sugartracker.presentation.screens.HomeScreen
import com.example.sugartracker.presentation.screens.InputScreen
import com.example.sugartracker.presentation.screens.TrendsScreen
import com.example.sugartracker.presentation.theme.SugarTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WearApp()
        }
    }
}

@Composable
fun WearApp() {
    val navController = rememberSwipeDismissableNavController()
    val viewModel: MainViewModel = viewModel(factory = MainViewModel.Factory)

    SugarTrackerTheme {
        SwipeDismissableNavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.fillMaxSize()
        ) {
            composable("home") {
                HomeScreen(
                    viewModel = viewModel,
                    onNavigateToHistory = { navController.navigate("history") },
                    onNavigateToTrends = { navController.navigate("trends") },
                    onNavigateToInput = { navController.navigate("input") }
                )
            }
            composable("input") {
                InputScreen(
                    viewModel = viewModel,
                    onSave = { navController.popBackStack() }
                )
            }
            composable("history") {
                HistoryScreen(viewModel = viewModel)
            }
            composable("trends") {
                TrendsScreen(viewModel = viewModel)
            }
        }
    }
}
