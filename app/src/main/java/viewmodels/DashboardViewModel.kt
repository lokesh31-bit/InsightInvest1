package com.example.insightinvest.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.insightinvest.data.CompanyRepository
import com.example.insightinvest.model.CompanyProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DashboardViewModel(private val repository: CompanyRepository = CompanyRepository()) : ViewModel() {

    private val _recentCompanies = MutableStateFlow<List<CompanyProfile>>(emptyList())
    val recentCompanies = _recentCompanies.asStateFlow()

    init {
        fetchRecentCompanies()
    }

    fun fetchRecentCompanies() {
        viewModelScope.launch {
            try {
                val companies = repository.getRecentCompanies() // Fetch from your API or database
                _recentCompanies.value = companies
            } catch (e: Exception) {
                _recentCompanies.value = emptyList()
            }
        }
    }

    fun searchCompanies(query: String) {
        viewModelScope.launch {
            try {
                val results = repository.searchCompanies(query)
                _recentCompanies.value = results
            } catch (e: Exception) {
                _recentCompanies.value = emptyList()
            }
        }
    }
}
