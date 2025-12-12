package com.example.studysmartplanner.auth

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState = _authState.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    init {
        // 🔥 Listener triggers on every login/logout/launch
        auth.addAuthStateListener { firebaseAuth ->
            _authState.value =
                if (firebaseAuth.currentUser == null)
                    AuthState.Unauthenticated
                else
                    AuthState.Authenticated
        }
    }

    fun login(email: String, password: String) {
        _loading.value = true
        _error.value = null

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                _loading.value = false
                if (!task.isSuccessful) {
                    _error.value = task.exception?.message ?: "Login failed"
                }
            }
    }

    fun register(email: String, password: String, onSuccess: () -> Unit) {
        _loading.value = true
        _error.value = null

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                _loading.value = false
                if (task.isSuccessful) {
                    onSuccess()
                } else {
                    _error.value = task.exception?.message ?: "Registration failed"
                }
            }
    }
}
