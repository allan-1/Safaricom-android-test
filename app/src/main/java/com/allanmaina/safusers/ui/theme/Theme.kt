package com.allanmaina.safusers.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val primaryBlue = Color(0xFF1A73E8)
private val primaryBlueDark = Color(0xFF8AB4F8)
private val surface = Color(0xFFF8F9FA)
private val surfaceDark = Color(0xFF1C1C1E)
private val onSurface = Color(0xFF202124)
private val onSurfaceDark = Color(0xFFE8EAED)
private val premiumGold = Color(0xFFF9AB00)
private val verifiedGreen = Color(0xFF34A853)

private val LightColors = lightColorScheme(
    primary = primaryBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD2E3FC),
    onPrimaryContainer = Color(0xFF041E49),
    surface = surface,
    onSurface = onSurface,
    surfaceVariant = Color(0xFFE8F0FE),
    background = Color(0xFFF1F3F4),
    onBackground = onSurface,
    error = Color(0xFFB3261E),
    outline = Color(0xFFDADCE0),
)

private val DarkColors = darkColorScheme(
    primary = primaryBlueDark,
    onPrimary = Color(0xFF00174F),
    primaryContainer = Color(0xFF284777),
    onPrimaryContainer = Color(0xFFD2E3FC),
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = Color(0xFF2D2D2D),
    background = Color(0xFF131314),
    onBackground = onSurfaceDark,
    error = Color(0xFFF2B8B5),
    outline = Color(0xFF444746),
)

// Expose semantic colours for use in composables
val PremiumGold = premiumGold
val VerifiedGreen = verifiedGreen

@Composable
fun UserDirectoryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = MaterialTheme.typography,
        content = content,
    )
}
