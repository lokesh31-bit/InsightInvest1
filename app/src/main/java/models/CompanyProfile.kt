package com.example.insightinvest.model

data class CompanyProfile(
    val ticker: String = "",
    val name: String = "",
    val industry: String = "",
    val sector: String = "",
    val marketCap: String? = null,
    val peRatio: String? = null,
    val dividendYield: String? = null,
    val description: String? = null
)
