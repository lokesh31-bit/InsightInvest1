@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.insightinvest.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.insightinvest.ui.dashboard.DashboardViewModel

// Reuse InsightInvest theme colors
private val PrimaryColor = Color(0xFF0D47A1)
private val SecondaryColor = Color(0xFF1976D2)
private val AccentColor = Color(0xFFFFA000)
private val CardBackground = Color(0xFFE3F2FD)
private val BackgroundColor = Color(0xFFF5F5F5)

@Composable
fun SearchCompanyScreen(navController: NavController,viewModel: DashboardViewModel) {
    var query by remember { mutableStateOf("") }
    var results by remember { mutableStateOf(listOf<String>()) } // Temporary list

    Scaffold(
        containerColor = BackgroundColor
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Company Name or Ticker") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    // Simulate search results
                    results = listOf("${query.uppercase()} Inc.", "${query.uppercase()} Corp.")
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = SecondaryColor)
            ) {
                Text("Search", color = Color.White, fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(results) { company ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable { navController.navigate("report/$company") }
                            .shadow(2.dp, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = CardBackground)
                    ) {
                        Text(
                            text = company,
                            modifier = Modifier.padding(16.dp),
                            fontWeight = FontWeight.SemiBold,
                            color = PrimaryColor,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}
