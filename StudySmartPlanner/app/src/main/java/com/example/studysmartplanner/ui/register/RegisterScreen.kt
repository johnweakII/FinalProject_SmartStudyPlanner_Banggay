package com.example.studysmartplanner.ui.register

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studysmartplanner.auth.AuthViewModel

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onLoginClick: () -> Unit
) {
    val authViewModel: AuthViewModel = viewModel()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var localError by remember { mutableStateOf<String?>(null) }
    var passwordVisible by remember { mutableStateOf(false) }

    val loading by authViewModel.loading.collectAsState()
    val firebaseError by authViewModel.error.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Register", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                localError = null
            },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth().padding(top = 20.dp)
        )

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                localError = null
            },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = null
                    )
                }
            }
        )

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
                localError = null
            },
            label = { Text("Confirm password") },
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )

        // Show validation errors
        if (!localError.isNullOrEmpty()) {
            Text(localError!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 10.dp))
        }

        // Firebase errors
        if (!firebaseError.isNullOrEmpty()) {
            Text(firebaseError!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 10.dp))
        }

        Button(
            onClick = {

                // --- Local validation first ---
                if (email.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
                    localError = "All fields must be filled"
                    return@Button
                }
                if (!email.contains("@") || !email.contains(".")) {
                    localError = "Invalid email format"
                    return@Button
                }
                if (password.length < 6) {
                    localError = "Password must be at least 6 characters"
                    return@Button
                }
                if (password != confirmPassword) {
                    localError = "Passwords do not match"
                    return@Button
                }

                // --- If local validation passes → Firebase ---
                authViewModel.register(email.trim(), password) {
                    onRegisterSuccess()
                }

            },
            enabled = !loading,
            modifier = Modifier.fillMaxWidth().padding(top = 20.dp)
        ) {
            if (loading) CircularProgressIndicator(modifier = Modifier.size(20.dp))
            else Text("Create Account")
        }

        TextButton(onClick = onLoginClick, modifier = Modifier.padding(top = 10.dp)) {
            Text("Already have an account? Login")
        }
    }
}
