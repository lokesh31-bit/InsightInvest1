package com.example.insightinvest.model

data class User(
    val uid: String,
    val name: String?,
    val email: String?,
    val profileImageUrl: String? = null
)
