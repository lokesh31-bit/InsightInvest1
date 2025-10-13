package com.example.insightinvest.model

data class StockQuote(
    val symbol: String,
    val price: Double?,
    val changePercent: Double?,
    val dayHigh: Double?,
    val dayLow: Double?,
    val open: Double?,
    val previousClose: Double?,
    val volume: Long?
)
