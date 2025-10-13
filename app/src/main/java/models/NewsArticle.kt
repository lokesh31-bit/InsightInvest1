package com.example.insightinvest.model

data class NewsArticle(
    val title: String,
    val source: String,
    val url: String,
    val publishedDate: String,
    val summary: String?
)
