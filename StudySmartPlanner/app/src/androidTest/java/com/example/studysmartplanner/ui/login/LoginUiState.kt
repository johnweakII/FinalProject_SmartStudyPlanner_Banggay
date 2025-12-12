package com.example.studysmartplanner.ui.login

data class LoginUiState(
    val email: String = "",
    val password: String = ""
) {
    val isValid: Boolean
        get() = email.isNotBlank() && password.isNotBlank()
}
