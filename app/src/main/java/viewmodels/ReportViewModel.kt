package com.example.insightinvest.ui.report

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.insightinvest.data.CompanyReportRepository
import com.example.insightinvest.model.CompanyReport
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ReportViewModel(private val repository: CompanyReportRepository) : ViewModel() {

    // Company report data
    private val _report = MutableStateFlow<CompanyReport?>(null)
    val report = _report.asStateFlow()

    // Loading state
    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    // Fetch report for a given ticker
    fun fetchReport(ticker: String) {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val data = repository.getCompanyReport(ticker)
                _report.value = data
            } catch (e: Exception) {
                _report.value = null
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Factory to pass repository when creating ViewModel
    class Factory(private val repository: CompanyReportRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(ReportViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return ReportViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
