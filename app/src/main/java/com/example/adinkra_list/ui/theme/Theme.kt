package com.example.adinkra_list.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = TerracottaPrimaryDark,
    onPrimary = TerracottaOnPrimaryDark,
    primaryContainer = TerracottaContainerDark,
    onPrimaryContainer = TerracottaOnContainerDark,
    secondary = OchreSecondaryDark,
    onSecondary = OchreOnSecondaryDark,
    secondaryContainer = OchreContainerDark,
    onSecondaryContainer = OchreOnContainerDark,
    tertiary = ForestTertiaryDark,
    onTertiary = ForestOnTertiaryDark,
    tertiaryContainer = ForestContainerDark,
    onTertiaryContainer = ForestOnContainerDark,
    background = EbonyBackgroundDark,
    onBackground = BoneOnSurfaceDark,
    surface = EspressoSurfaceDark,
    onSurface = BoneOnSurfaceDark,
    surfaceVariant = UmberSurfaceVariantDark,
    onSurfaceVariant = SandOnSurfaceVariantDark,
    outline = WarmOutlineDark,
    outlineVariant = WarmOutlineDark,
)

private val LightColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = TerracottaOnPrimary,
    primaryContainer = TerracottaContainer,
    onPrimaryContainer = TerracottaOnContainer,
    secondary = OchreSecondary,
    onSecondary = OchreOnSecondary,
    secondaryContainer = OchreContainer,
    onSecondaryContainer = OchreOnContainer,
    tertiary = ForestTertiary,
    onTertiary = ForestOnTertiary,
    tertiaryContainer = ForestContainer,
    onTertiaryContainer = ForestOnContainer,
    background = ClothBackgroundLight,
    onBackground = InkOnSurfaceLight,
    surface = LinenSurfaceLight,
    onSurface = InkOnSurfaceLight,
    surfaceVariant = SandstoneSurfaceVariantLight,
    onSurfaceVariant = UmberOnSurfaceVariantLight,
    outline = WarmOutlineLight,
    outlineVariant = WarmOutlineLight,
)

@Composable
fun AdinkraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}