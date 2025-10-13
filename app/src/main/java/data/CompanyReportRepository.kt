package com.example.insightinvest.data

import com.example.insightinvest.model.CompanyReport
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import com.example.insightinvest.network.ApiService
import kotlin.jvm.java

class CompanyReportRepository(private val apiService: ApiService) {
    private val db = FirebaseFirestore.getInstance()

    suspend fun getCompanyReport(ticker: String): CompanyReport? {
        return try {
            val snapshot = db.collection("companyReports")
                .document(ticker)
                .get()
                .await()

            snapshot.toObject(CompanyReport::class.java)
        } catch (e: Exception) {
            null
        }
    }
}
