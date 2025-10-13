package com.example.insightinvest.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ============================
// Colors
// ============================
val PrimaryColor = Color(0xFF0D47A1)      // Deep Blue
val PrimaryVariant = Color(0xFF1565C0)
val AccentColor = Color(0xFFFFA000)       // Amber
val BackgroundColor = Color(0xFFF5F5F5)   // Light Gray
val SurfaceColor = Color(0xFFFFFFFF)
val ErrorColor = Color(0xFFD32F2F)        // Red

// ============================
// Typography
// ============================
val InsightTypography = Typography(
    titleLarge = androidx.compose.ui.text.TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.SansSerif
    ),
    titleMedium = androidx.compose.ui.text.TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        fontFamily = FontFamily.SansSerif
    ),
    bodyLarge = androidx.compose.ui.text.TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal,
        fontFamily = FontFamily.SansSerif
    ),
    bodyMedium = androidx.compose.ui.text.TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        fontFamily = FontFamily.SansSerif
    )
)

// ============================
// Shapes
// ============================
val InsightShapes = Shapes(
    small = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
    medium = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
    large = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
)

// ============================
// Theme
// ============================
@Composable
fun InsightInvestTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = PrimaryColor,
            onPrimary = Color.White,
            primaryContainer = PrimaryVariant,
            secondary = AccentColor,
            onSecondary = Color.White,
            background = BackgroundColor,
            surface = SurfaceColor,
            error = ErrorColor
        ),
        typography = InsightTypography,
        shapes = InsightShapes,
        content = content
    )
}
