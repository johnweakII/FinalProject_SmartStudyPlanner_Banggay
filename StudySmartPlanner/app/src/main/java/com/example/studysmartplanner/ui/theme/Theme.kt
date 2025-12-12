package com.example.studysmartplanner.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// --------------------
// Minimalist Dark Theme
// --------------------
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF8A9EFF),        // soft blue accent
    onPrimary = Color.Black,

    secondary = Color(0xFF3D4A61),      // desaturated bluish-gray
    onSecondary = Color.White,

    tertiary = Color(0xFFEFB8C8),

    background = Color(0xFF0B0D0F),     // deep elegant dark
    onBackground = Color(0xFFE6E6E6),

    surface = Color(0xFF101214),        // dark surface
    onSurface = Color(0xFFE6E6E6),

    surfaceVariant = Color(0xFF1A1D20),
    onSurfaceVariant = Color(0xFFB8BEC6),

    outline = Color(0xFF2B2E32)         // soft borders
)

// --------------------
// Minimalist Light Theme
// --------------------
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF4A63FF),
    onPrimary = Color.White,

    secondary = Color(0xFF62728C),
    onSecondary = Color.White,

    tertiary = Color(0xFF775A6A),

    background = Color(0xFFF9FAFB),     // near-white clean UI
    onBackground = Color(0xFF1A1D20),

    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1A1D20),

    surfaceVariant = Color(0xFFE5E7EB),
    onSurfaceVariant = Color(0xFF3D4148),

    outline = Color(0xFFC9CED6)
)

@Composable
fun StudySmartPlannerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme =
        when {
            dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                val context = LocalContext.current
                if (darkTheme) dynamicDarkColorScheme(context)
                else dynamicLightColorScheme(context)
            }

            darkTheme -> DarkColorScheme
            else -> LightColorScheme
        }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes(),
        content = content
    )
}
