package com.example.insightinvest.network

import com.example.insightinvest.model.Report
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @GET("api/reports")
    fun getReports(): Call<List<Report>>

    @POST("api/reports")
    fun createReport(@Body report: Report): Call<Map<String, String>>
}
