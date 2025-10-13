package com.example.insightinvest.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

object FirestoreHelper {
    private val db = FirebaseFirestore.getInstance()
    private val user = FirebaseAuth.getInstance().currentUser

    fun addRecentCompany(companyName: String, ticker: String) {
        user?.uid?.let { uid ->
            val data = hashMapOf(
                "name" to companyName,
                "ticker" to ticker
            )
            db.collection("users").document(uid)
                .collection("recentCompanies")
                .add(data)
        }
    }

    fun getRecentCompanies(callback: (List<Map<String, String>>) -> Unit) {
        user?.uid?.let { uid ->
            db.collection("users").document(uid)
                .collection("recentCompanies")
                .get()
                .addOnSuccessListener { result ->
                    val list = result.map { doc ->
                        mapOf(
                            "name" to (doc["name"] as? String ?: ""),
                            "ticker" to (doc["ticker"] as? String ?: "")
                        )
                    }
                    callback(list)
                }
        }
    }
}
