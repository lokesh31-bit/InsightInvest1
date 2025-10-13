package com.example.insightinvest.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

// UI state data class
data class RegistrationUiState(
    val displayName: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    val isRegistrationSuccessful: Boolean = false,
    val error: String? = null
)

class AuthViewModel : ViewModel() {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    private val _uiState = MutableStateFlow(RegistrationUiState())
    val uiState = _uiState.asStateFlow()

    fun onDisplayNameChange(newValue: String) {
        _uiState.update { it.copy(displayName = newValue) }
    }

    fun onEmailChange(newValue: String) {
        _uiState.update { it.copy(email = newValue) }
    }

    fun onPasswordChange(newValue: String) {
        _uiState.update { it.copy(password = newValue) }
    }

    fun onConfirmPasswordChange(newValue: String) {
        _uiState.update { it.copy(confirmPassword = newValue) }
    }

    fun registerUser() {
        val state = _uiState.value

        // --- Input Validation ---
        when {
            state.displayName.isBlank() || state.email.isBlank() || state.password.isBlank() -> {
                _uiState.update { it.copy(error = "All fields must be filled.") }
                return
            }
            state.password.length < 6 -> {
                _uiState.update { it.copy(error = "Password must be at least 6 characters.") }
                return
            }
            state.password != state.confirmPassword -> {
                _uiState.update { it.copy(error = "Passwords do not match.") }
                return
            }
        }

        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            try {
                // Create user with email and password
                val authResult = auth.createUserWithEmailAndPassword(state.email, state.password).await()

                // Update the user's display name
                val profileUpdates = UserProfileChangeRequest.Builder()
                    .setDisplayName(state.displayName)
                    .build()
                authResult.user?.updateProfile(profileUpdates)?.await()

                // Registration successful
                _uiState.update { it.copy(isLoading = false, isRegistrationSuccessful = true) }

            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.localizedMessage ?: "Registration failed") }
            }
        }
    }
}
