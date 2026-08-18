package com.example.todozer.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

@Composable
fun TodozerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    isAmoled: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            val baseScheme = if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            if (darkTheme && isAmoled) {
                baseScheme.copy(
                    background = AmoledBlack,
                    surface = AmoledBlack,
                    surfaceVariant = AmoledBlack,
                    surfaceContainer = AmoledBlack,
                    surfaceContainerLow = AmoledBlack,
                    surfaceContainerLowest = AmoledBlack,
                    surfaceContainerHigh = AmoledBlack,
                    surfaceContainerHighest = AmoledBlack
                )
            } else {
                baseScheme
            }
        }

        darkTheme -> {
            if (isAmoled) {
                DarkColorScheme.copy(
                    background = AmoledBlack,
                    surface = AmoledBlack,
                    surfaceVariant = AmoledBlack
                )
            } else {
                DarkColorScheme
            }
        }
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
