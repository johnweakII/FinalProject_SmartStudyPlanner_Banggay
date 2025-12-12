package com.example.studysmartplanner.ui.login

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.viewModelScope
import com.example.studysmartplanner.di.AppModule
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val _uiState = mutableStateOf(LoginUiState())
    val uiState: State<LoginUiState> = _uiState

    fun onEmailChange(newEmail: String) {
        _uiState.value = _uiState.value.copy(email = newEmail)
    }

    fun onPasswordChange(newPassword: String) {
        _uiState.value = _uiState.value.copy(password = newPassword)
    }
    fun login(onSuccess: () -> Unit) {
        val email = _uiState.value.email
        val password = _uiState.value.password

        if (email.isBlank() || password.isBlank()) {
            _uiState.value = _uiState.value.copy(errorMessage = "Email and password required")
            return
        }

        // Temporary login check
        if (email == "admin@gmail.com" && password == "123456") {
            viewModelScope.launch {
                AppModule.dataStore.saveLoginSession(email)
            }
            onSuccess()
        } else {
            _uiState.value = _uiState.value.copy(errorMessage = "Invalid credentials")
        }
    }}

