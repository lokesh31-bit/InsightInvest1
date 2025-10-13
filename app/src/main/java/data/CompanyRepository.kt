package com.example.insightinvest.data

import com.example.insightinvest.model.CompanyProfile
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

/**
 * Repository class responsible for fetching company data from Firestore.
 */
class CompanyRepository {

    private val db = FirebaseFirestore.getInstance()
    private val companiesCollection = db.collection("companies")

    companion object {
        // Defines the number of companies to fetch for the dashboard view.
        private const val RECENT_COMPANIES_LIMIT = 10L
    }

    /**
     * Fetches a limited list of companies to display on the dashboard.
     * This is efficient and avoids loading the entire dataset.
     * This function fixes the "Unresolved reference" build error.
     *
     * @return A list of [CompanyProfile] objects or an empty list on failure.
     */
    suspend fun getRecentCompanies(): List<CompanyProfile> {
        return try {
            val snapshot = companiesCollection
                .limit(RECENT_COMPANIES_LIMIT)
                .get()
                .await()
            snapshot.documents.map { doc -> mapDocumentToCompanyProfile(doc) }
        } catch (e: Exception) {
            // In a production app, you would log this exception (e.g., using Firebase Crashlytics)
            println("Error fetching recent companies: ${e.message}")
            emptyList()
        }
    }

    /**
     * Searches for companies where the name starts with the given query text.
     * This is essential for implementing the search functionality in the app.
     * Note: This requires a Firestore index on the 'name' field.
     * The '\uf8ff' character is a special trick to create a range for "starts with" queries in Firestore.
     *
     * @param query The text to search for at the beginning of a company's name.
     * @return A list of matching [CompanyProfile] objects or an empty list.
     */
    suspend fun searchCompanies(query: String): List<CompanyProfile> {
        if (query.isBlank()) {
            return emptyList()
        }
        return try {
            val snapshot = companiesCollection
                .orderBy("name")
                .whereGreaterThanOrEqualTo("name", query)
                .whereLessThanOrEqualTo("name", query + '\uf8ff')
                .get()
                .await()
            snapshot.documents.map { doc -> mapDocumentToCompanyProfile(doc) }
        } catch (e: Exception) {
            println("Error searching companies: ${e.message}")
            emptyList()
        }
    }

    /**
     * Fetches all companies from the Firestore collection.
     * Renamed from getCompanies() for clarity. Use with caution, as this can be
     * slow and costly if the collection contains a large number of documents.
     *
     * @return The complete list of [CompanyProfile] objects or an empty list on failure.
     */
    suspend fun getAllCompanies(): List<CompanyProfile> {
        return try {
            val snapshot = companiesCollection.get().await()
            snapshot.documents.map { doc -> mapDocumentToCompanyProfile(doc) }
        } catch (e: Exception) {
            println("Error fetching all companies: ${e.message}")
            emptyList()
        }
    }

    /**
     * A private helper function to map a Firestore DocumentSnapshot to a CompanyProfile data class.
     * This avoids code duplication across the public functions.
     *
     * @param doc The DocumentSnapshot from a Firestore query.
     * @return A [CompanyProfile] object.
     */
    private fun mapDocumentToCompanyProfile(doc: com.google.firebase.firestore.DocumentSnapshot): CompanyProfile {
        return CompanyProfile(
            ticker = doc.getString("ticker") ?: "",
            name = doc.getString("name") ?: "",
            sector = doc.getString("sector") ?: "",
            industry = doc.getString("industry") ?: ""
        )
    }
}