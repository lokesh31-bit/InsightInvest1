package com.example.insightinvest.model

data class FinancialReport(
    val symbol: String,
    val year: Int,
    val revenue: Double?,
    val netIncome: Double?,
    val eps: Double?,
    val totalAssets: Double?,
    val totalLiabilities: Double?,
    val cashFlow: Double?
)
