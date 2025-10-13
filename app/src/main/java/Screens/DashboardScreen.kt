@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.insightinvest.ui.screen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.insightinvest.ui.dashboard.DashboardViewModel

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: DashboardViewModel
) {
    val recentCompanies by viewModel.recentCompanies.collectAsState(initial = emptyList())

    val gradientBackground = Brush.verticalGradient(
        colors = listOf(Color(0xFF1A73E8), Color(0xFF0F9D58))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "InsightInvest",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A73E8),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(brush = gradientBackground)
                .padding(padding)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // --- METRICS CARDS SECTION ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MetricCard(title = "Portfolio ↑", value = "+12.4%", color = Color(0xFF43A047))
                MetricCard(title = "Sentiment 😊", value = "Bullish", color = Color(0xFF1E88E5))
                MetricCard(title = "Insights 📰", value = "5 New", color = Color(0xFFFFA000))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- FEATURE GRID ---
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(260.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    DashboardFeatureCard("🔍 Search Company", Color(0xFF2196F3)) {
                        navController.navigate("searchCompany")
                    }
                }
                item {
                    DashboardFeatureCard("📊 View Reports", Color(0xFF43A047)) {
                        navController.navigate("report/AAPL")
                    }
                }
                item {
                    DashboardFeatureCard("👤 Profile", Color(0xFF673AB7)) {
                        navController.navigate("profile")
                    }
                }
                item {
                    DashboardFeatureCard("⚙️ Settings", Color(0xFFFFA000)) {
                        navController.navigate("settings")
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- RECENT COMPANIES SECTION ---
            Text(
                text = "Recent Companies",
                style = MaterialTheme.typography.titleMedium.copy(
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                items(recentCompanies) { company ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable { navController.navigate("report/${company.ticker}") },
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    company.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Color(0xFF1A73E8)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text("Ticker: ${company.ticker}", color = Color.Gray)
                                Text("Sector: ${company.sector}", color = Color.Gray)
                                Text("Industry: ${company.industry}", color = Color.Gray)
                            }
                            Text("→", color = Color(0xFF0F9D58), fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Logout Button
            Button(
                onClick = {
                    navController.navigate("login") { popUpTo("dashboard") { inclusive = true } }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
            ) {
                Text("Logout", color = Color.White, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun DashboardFeatureCard(
    title: String,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.9f)),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun MetricCard(title: String, value: String, color: Color) {
    Card(
        modifier = Modifier
            .height(90.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, color = Color.White.copy(0.9f), fontSize = 14.sp)
            Text(
                value,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
    }
}
