@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.insightinvest.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.insightinvest.ui.report.ReportViewModel

// Reuse colors
private val PrimaryColor = Color(0xFF0D47A1)
private val AccentColor = Color(0xFFFFA000)
private val BackgroundColor = Color(0xFFF5F5F5)

@Composable
fun ReportScreen(navController: NavController, ticker: String, viewModel: ReportViewModel) {
    val report by viewModel.report.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(ticker) { viewModel.fetchReport(ticker) }

    Scaffold(
// This is the corrected line
        topBar = { TopAppBar(title = { Text("Report: $ticker", fontWeight = FontWeight.Bold) }, colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryColor, titleContentColor = Color.White)) },        containerColor = BackgroundColor
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.padding(16.dp), color = AccentColor)
            } else {
                report?.let {
                    Text(it.name, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = PrimaryColor)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Ticker: ${it.ticker}", fontSize = 16.sp)
                    Text("Market Cap: ${it.marketCap ?: "N/A"}", fontSize = 16.sp)
                    Text("P/E Ratio: ${it.peRatio ?: "N/A"}", fontSize = 16.sp)
                    Text("Dividend Yield: ${it.dividendYield ?: "N/A"}", fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    it.description?.let { desc ->
                        Text(desc, fontSize = 14.sp, color = Color.DarkGray)
                    }
                } ?: run {
                    Text("Report not available", fontSize = 16.sp, color = Color.Red)
                }
            }
        }
    }
}
