package com.example.studysmartplanner.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.studysmartplanner.di.AppModule
import com.example.studysmartplanner.navigation.NavRoutes
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(navController: NavHostController) {
    val scope = rememberCoroutineScope()
    val auth = FirebaseAuth.getInstance()

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Settings", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
        Spacer(Modifier.height(32.dp))

        Button(onClick = {
            scope.launch {
                try { AppModule.dataStore.clearSession() } catch (_: Exception) {}
                try { auth.signOut() } catch (_: Exception) {}
                navController.navigate(NavRoutes.LOGIN) { popUpTo(0) }
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Logout")
        }
    }
}
