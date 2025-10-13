package com.example.insightinvest

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.insightinvest.data.CompanyReportRepository
import com.example.insightinvest.network.ApiService
import com.example.insightinvest.ui.dashboard.DashboardViewModel
import com.example.insightinvest.ui.report.ReportViewModel
import com.example.insightinvest.ui.screen.*
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val apiService = remember {
        Retrofit.Builder()
            // TODO: Replace with your actual base URL
            .baseUrl("https://your.api.base.url/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            // TODO: Replace with your actual ApiService interface class
            .create(ApiService::class.java)
    }

    // Create ViewModels once
    val dashboardViewModel = remember { DashboardViewModel() }
    val reportViewModel = remember { ReportViewModel(CompanyReportRepository(apiService)) }

    NavHost(navController = navController, startDestination = "login") {

        // Login Screen
        composable("login") { LoginScreen(navController) }

        // Register Screen
        composable("register") { RegisterScreen(navController) }

        // Dashboard Screen
        composable("dashboard") {
            DashboardScreen(
                navController = navController,
                viewModel = dashboardViewModel
            )
        }

        // Profile Screen
        composable("profile") { ProfileScreen(navController) }

        // Search Company Screen
        composable("searchCompany") {
            SearchCompanyScreen(
                navController = navController,
                viewModel = dashboardViewModel // Optional if search uses dashboard data
            )
        }

        // Report Screen with ticker parameter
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

        // Settings Screen
        composable("settings") { SettingsScreen(navController) }
    }
}
