package com.example.studysmartplanner.ui.splash

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.delay
import com.example.studysmartplanner.navigation.NavRoutes
import com.example.studysmartplanner.R

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SplashScreen(navController: NavController) {

    val scale = remember { Animatable(0.8f) }
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {

        // Splash animation
        alpha.animateTo(1f, tween(1200))
        scale.animateTo(1f, tween(1000))

        delay(2000)

        navController.navigate(NavRoutes.ONBOARDING) {
            popUpTo(NavRoutes.SPLASH) { inclusive = true }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = rememberAsyncImagePainter(R.drawable.a),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer(
                    scaleX = scale.value,
                    scaleY = scale.value,
                    alpha = alpha.value
                ),
            contentScale = ContentScale.Crop
        )
    }
}
