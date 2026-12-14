package com.diegofelipe.appmyphone.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

/**
 * Adaptive minimalist Material 3 theme for **app-my-phone**.
 *
 * Automatically switches between warm stone light colors and matte charcoal dark colors
 * while providing [AppSpacing] and [AppMotion] tokens via [AppMyPhoneThemeTokens].
 */
@Composable
fun AppMyPhoneTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(
        LocalAppSpacing provides AppSpacing(),
        LocalAppMotion provides AppMotion(),
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppMyPhoneTypography,
            shapes = AppMyPhoneShapes,
            content = content,
        )
    }
}

/**
 * Accessor for design-system tokens scoped to the current [AppMyPhoneTheme] composition.
 */
object AppMyPhoneThemeTokens {
    /** Spacing scale tokens (`xs` through `xxl`). */
    val spacing: AppSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalAppSpacing.current

    /** Sober animation timing and easing tokens. */
    val motion: AppMotion
        @Composable
        @ReadOnlyComposable
        get() = LocalAppMotion.current
}
