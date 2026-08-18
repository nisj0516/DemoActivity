package com.demoactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.demoactivity.catalog.DemoId
import com.demoactivity.catalog.DemoScreen
import com.demoactivity.catalog.HomeScreen
import com.demoactivity.ui.theme.DemoActivityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoActivityTheme {
                DemoApp()
            }
        }
    }
}

@Composable
fun DemoApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(onOpen = { id -> navController.navigate("demo/${id.name}") })
        }
        composable(
            route = "demo/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType }),
        ) { entry ->
            val raw = entry.arguments?.getString("id") ?: DemoId.ContentSize.name
            val id = runCatching { DemoId.valueOf(raw) }.getOrDefault(DemoId.ContentSize)
            DemoScreen(id = id, onBack = { navController.popBackStack() })
        }
    }
}
