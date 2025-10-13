package com.example.insightinvest.model

data class CompanyReport(
    val name: String = "",
    val ticker: String = "",
    val marketCap: String? = null,
    val peRatio: String? = null,
    val dividendYield: String? = null,
    val description: String? = null
)
