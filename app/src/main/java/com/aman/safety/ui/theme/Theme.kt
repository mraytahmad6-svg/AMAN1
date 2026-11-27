package com.aman.safety.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val AmanTealPrimary = Color(0xFF0D9488)
val AmanTealDark = Color(0xFF0F766E)
val AmanTealSoft = Color(0xFFCCFBF1)
val AmanTealSurface = Color(0xFFF0FDFA)
val AmanWhite = Color(0xFFFFFFFF)
val AmanLightGray = Color(0xFFF4F6F8)
val AmanBorderGray = Color(0xFFE2E8F0)
val AmanTextPrimary = Color(0xFF0F172A)
val AmanTextSecondary = Color(0xFF475569)
val AmanEmergencyRed = Color(0xFFDC2626)
val AmanEmergencyRedSoft = Color(0xFFFEE2E2)
val AmanAmber = Color(0xFFB45309)
val AmanAmberSoft = Color(0xFFFEF3C7)

private val AmanLightColorScheme = lightColorScheme(
    primary = AmanTealPrimary,
    onPrimary = Color.White,
    primaryContainer = AmanTealSoft,
    onPrimaryContainer = AmanTealDark,
    secondary = AmanTealDark,
    onSecondary = Color.White,
    secondaryContainer = AmanTealSurface,
    onSecondaryContainer = AmanTealDark,
    background = AmanLightGray,
    onBackground = AmanTextPrimary,
    surface = AmanWhite,
    onSurface = AmanTextPrimary,
    surfaceVariant = AmanLightGray,
    onSurfaceVariant = AmanTextSecondary,
    outline = AmanBorderGray,
    error = AmanEmergencyRed,
    onError = Color.White,
    errorContainer = AmanEmergencyRedSoft,
    onErrorContainer = AmanEmergencyRed
)

private val AmanTypography = Typography(
    headlineLarge = TextStyle(
        fontSize = 26.sp,
        lineHeight = 34.sp,
        fontWeight = FontWeight.Bold,
        color = AmanTextPrimary
    ),
    headlineMedium = TextStyle(
        fontSize = 22.sp,
        lineHeight = 30.sp,
        fontWeight = FontWeight.Bold,
        color = AmanTextPrimary
    ),
    titleLarge = TextStyle(
        fontSize = 18.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.SemiBold,
        color = AmanTextPrimary
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.SemiBold,
        color = AmanTextPrimary
    ),
    bodyLarge = TextStyle(
        fontSize = 16.sp,
        lineHeight = 25.sp,
        fontWeight = FontWeight.Normal,
        color = AmanTextPrimary
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.Normal,
        color = AmanTextSecondary
    ),
    labelLarge = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.SemiBold
    ),
    labelSmall = TextStyle(
        fontSize = 11.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium
    )
)

@Composable
fun AmanTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AmanLightColorScheme,
        typography = AmanTypography,
        content = content
    )
}
