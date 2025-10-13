package com.example.insightinvest

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.insightinvest.data.CompanyReportRepository
import com.example.insightinvest.network.RetrofitClient
import com.example.insightinvest.ui.dashboard.DashboardViewModel
import com.example.insightinvest.ui.report.ReportViewModel
import com.example.insightinvest.ui.screen.*

/**
 * The main entry point of the application.
 * This activity is responsible for setting up the Compose content and initializing
 * the ViewModels that will be shared across different screens.
 */
class MainActivity : ComponentActivity() {

    // ViewModels are created using the activity KTX delegate, making them lifecycle-aware.
    private val dashboardViewModel: DashboardViewModel by viewModels()
    private val reportViewModel: ReportViewModel by viewModels {
        ReportViewModel.Factory(CompanyReportRepository(RetrofitClient.instance))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // REMOVED: The direct network call from onCreate has been removed.
        // This fixes both the "Unresolved reference 'api'" compile error and
        // prevents a potential "Application Not Responding" (ANR) crash.
        // Data fetching logic should live inside your ViewModels.

        Log.d("InsightInvest", "🚀 App started successfully!")
        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    // The ViewModels are passed down to the navigation graph,
                    // which then provides them to the appropriate screens.
                    AppNavigationGraph(
                        dashboardViewModel = dashboardViewModel,
                        reportViewModel = reportViewModel
                    )
                }
            }
        }
    }
}

/**
 * Centralized navigation graph for the InsightInvest app.
 * This composable defines all possible navigation routes and the screens
 * associated with them.
 */
@Composable
fun AppNavigationGraph(
    navController: NavHostController = rememberNavController(),
    dashboardViewModel: DashboardViewModel,
    reportViewModel: ReportViewModel
) {
    NavHost(navController = navController, startDestination = "login") {

        // Login
        composable("login") {
            LoginScreen(navController = navController)
        }

        // Register
        composable("register") {
            RegisterScreen(navController = navController)
        }

        // Dashboard
        composable("dashboard") {
            DashboardScreen(
                navController = navController,
                viewModel = dashboardViewModel
            )
        }

        // Profile
        composable("profile") {
            ProfileScreen(navController = navController)
        }

        // Search Company
        composable("searchCompany") {
            SearchCompanyScreen(
                navController = navController,
                viewModel = dashboardViewModel
            )
        }

        // Report screen with a dynamic ticker argument
        composable(
            route = "report/{ticker}",
            arguments = listOf(navArgument("ticker") { type = NavType.StringType })
        ) { backStackEntry ->
            val ticker = backStackEntry.arguments?.getString("ticker") ?: ""
            ReportScreen(
                navController = navController,
                ticker = ticker,
                viewModel = reportViewModel
            )
        }

        // Settings
        composable("settings") {
            SettingsScreen(navController = navController)
        }
    }
}