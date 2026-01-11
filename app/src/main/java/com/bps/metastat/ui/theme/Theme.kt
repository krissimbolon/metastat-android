package com.bps.metastat.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = BpsPrimary,
    onPrimary = BpsOnPrimary,
    primaryContainer = BpsPrimaryContainer,
    onPrimaryContainer = BpsOnPrimaryContainer,
    secondary = BpsSecondary,
    onSecondary = BpsOnSecondary,
    secondaryContainer = BpsSecondaryContainer,
    onSecondaryContainer = BpsOnSecondaryContainer,
    tertiary = BpsTertiary,
    onTertiary = BpsOnTertiary,
    tertiaryContainer = BpsTertiaryContainer,
    onTertiaryContainer = BpsOnTertiaryContainer,
    error = BpsError,
    onError = BpsOnError,
    errorContainer = BpsErrorContainer,
    onErrorContainer = BpsOnErrorContainer,
    background = BpsBackground,
    onBackground = BpsOnBackground,
    surface = BpsSurface,
    onSurface = BpsOnSurface,
    surfaceVariant = BpsSurfaceVariant,
    onSurfaceVariant = BpsOnSurfaceVariant,
    outline = BpsOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = BpsPrimaryDark,
    onPrimary = BpsOnPrimaryDark,
    primaryContainer = BpsPrimaryContainerDark,
    onPrimaryContainer = BpsOnPrimaryContainerDark,
    secondary = BpsSecondaryDark,
    onSecondary = BpsOnSecondaryDark,
    secondaryContainer = BpsSecondaryContainerDark,
    onSecondaryContainer = BpsOnSecondaryContainerDark,
    tertiary = BpsTertiaryDark,
    onTertiary = BpsOnTertiaryDark,
    tertiaryContainer = BpsTertiaryContainerDark,
    onTertiaryContainer = BpsOnTertiaryContainerDark,
    error = BpsErrorDark,
    onError = BpsOnErrorDark,
    errorContainer = BpsErrorContainerDark,
    onErrorContainer = BpsOnErrorContainerDark,
    background = BpsBackgroundDark,
    onBackground = BpsOnBackgroundDark,
    surface = BpsSurfaceDark,
    onSurface = BpsOnSurfaceDark,
    surfaceVariant = BpsSurfaceVariantDark,
    onSurfaceVariant = BpsOnSurfaceVariantDark,
    outline = BpsOutlineDark
)

@Composable
fun MetastatTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Set to true to enable Material You dynamic colors
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
