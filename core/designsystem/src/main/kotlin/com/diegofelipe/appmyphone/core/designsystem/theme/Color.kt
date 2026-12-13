package com.diegofelipe.appmyphone.core.designsystem.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Calm minimalist color tokens for **app-my-phone**.
 *
 * Light backgrounds (`#F6F4EF`) and dark backgrounds (`#141615`) match the system window
 * backgrounds configured in `themes.xml` so the transition from system launch to Compose
 * is seamless and flicker-free.
 */
object AppMyPhoneColors {
    // Light palette — Warm stone / off-white with soft sage accent
    val WarmStone = Color(0xFFF6F4EF)
    val WarmSurfaceLowest = Color(0xFFFAF9F5)
    val WarmSurfaceLow = Color(0xFFF2EFE9)
    val WarmSurface = Color(0xFFEFECE5)
    val WarmSurfaceHigh = Color(0xFFE8E4DC)
    val WarmSurfaceHighest = Color(0xFFE1DDD4)
    val SoftCharcoalInk = Color(0xFF1C1F1E)
    val MutedStoneInk = Color(0xFF555B58)
    val CalmSage = Color(0xFF5B7065)
    val CalmSageContainer = Color(0xFFDCE4DF)
    val CalmSageOnContainer = Color(0xFF1D2823)
    val WarmTaupe = Color(0xFF6E746C)
    val WarmTaupeContainer = Color(0xFFE6E6E0)
    val WarmTaupeOnContainer = Color(0xFF252824)
    val WarmSand = Color(0xFF7D7466)
    val WarmSandContainer = Color(0xFFEAE4DA)
    val WarmSandOnContainer = Color(0xFF2D2821)
    val LightOutline = Color(0xFF7D827E)
    val LightOutlineVariant = Color(0xFFD5D2CA)
    val LightError = Color(0xFF9E4747)
    val LightErrorContainer = Color(0xFFF4E1E1)
    val LightOnErrorContainer = Color(0xFF3E1515)

    // Dark palette — Matte charcoal / deep slate with muted sage/sand accent
    val MatteCharcoal = Color(0xFF141615)
    val CharcoalLowest = Color(0xFF0F1110)
    val CharcoalLow = Color(0xFF191C1B)
    val DeepSlate = Color(0xFF1D2120)
    val DeepSlateHigh = Color(0xFF252A28)
    val DeepSlateHighest = Color(0xFF2E3331)
    val BoneInk = Color(0xFFECEAE4)
    val MutedSlateInk = Color(0xFFA6ABA7)
    val MutedSage = Color(0xFF8FA89B)
    val MutedSageOnPrimary = Color(0xFF141C18)
    val MutedSageContainer = Color(0xFF2E3D36)
    val MutedSageOnContainer = Color(0xFFD4E2DA)
    val MutedSandSage = Color(0xFFA6ABA2)
    val MutedSandSageOnSecondary = Color(0xFF1B1E1A)
    val MutedSandSageContainer = Color(0xFF2C302B)
    val MutedSandSageOnContainer = Color(0xFFDFE2DB)
    val MutedSand = Color(0xFFB5AA99)
    val MutedSandOnTertiary = Color(0xFF211D17)
    val MutedSandContainer = Color(0xFF363128)
    val MutedSandOnContainer = Color(0xFFEAE3D7)
    val DarkOutline = Color(0xFF686E6A)
    val DarkOutlineVariant = Color(0xFF2C312F)
    val DarkError = Color(0xFFCF8A8A)
    val DarkOnError = Color(0xFF2B1212)
    val DarkErrorContainer = Color(0xFF4B2323)
    val DarkOnErrorContainer = Color(0xFFF5DADA)
}

/**
 * Light Material 3 color scheme using warm stone tones and a soft sage accent.
 */
val LightColorScheme: ColorScheme = lightColorScheme(
    primary = AppMyPhoneColors.CalmSage,
    onPrimary = AppMyPhoneColors.WarmStone,
    primaryContainer = AppMyPhoneColors.CalmSageContainer,
    onPrimaryContainer = AppMyPhoneColors.CalmSageOnContainer,
    secondary = AppMyPhoneColors.WarmTaupe,
    onSecondary = AppMyPhoneColors.WarmStone,
    secondaryContainer = AppMyPhoneColors.WarmTaupeContainer,
    onSecondaryContainer = AppMyPhoneColors.WarmTaupeOnContainer,
    tertiary = AppMyPhoneColors.WarmSand,
    onTertiary = AppMyPhoneColors.WarmStone,
    tertiaryContainer = AppMyPhoneColors.WarmSandContainer,
    onTertiaryContainer = AppMyPhoneColors.WarmSandOnContainer,
    background = AppMyPhoneColors.WarmStone,
    onBackground = AppMyPhoneColors.SoftCharcoalInk,
    surface = AppMyPhoneColors.WarmStone,
    onSurface = AppMyPhoneColors.SoftCharcoalInk,
    surfaceVariant = AppMyPhoneColors.WarmSurface,
    onSurfaceVariant = AppMyPhoneColors.MutedStoneInk,
    surfaceTint = AppMyPhoneColors.CalmSage,
    surfaceContainerLowest = AppMyPhoneColors.WarmSurfaceLowest,
    surfaceContainerLow = AppMyPhoneColors.WarmSurfaceLow,
    surfaceContainer = AppMyPhoneColors.WarmSurface,
    surfaceContainerHigh = AppMyPhoneColors.WarmSurfaceHigh,
    surfaceContainerHighest = AppMyPhoneColors.WarmSurfaceHighest,
    outline = AppMyPhoneColors.LightOutline,
    outlineVariant = AppMyPhoneColors.LightOutlineVariant,
    error = AppMyPhoneColors.LightError,
    onError = AppMyPhoneColors.WarmSurfaceLowest,
    errorContainer = AppMyPhoneColors.LightErrorContainer,
    onErrorContainer = AppMyPhoneColors.LightOnErrorContainer,
    inverseSurface = Color(0xFF2A2D2C),
    inverseOnSurface = AppMyPhoneColors.BoneInk,
    inversePrimary = AppMyPhoneColors.MutedSage,
    scrim = Color(0xFF000000),
)

/**
 * Dark Material 3 color scheme using matte charcoal / deep slate tones and a muted sage-sand accent.
 */
val DarkColorScheme: ColorScheme = darkColorScheme(
    primary = AppMyPhoneColors.MutedSage,
    onPrimary = AppMyPhoneColors.MutedSageOnPrimary,
    primaryContainer = AppMyPhoneColors.MutedSageContainer,
    onPrimaryContainer = AppMyPhoneColors.MutedSageOnContainer,
    secondary = AppMyPhoneColors.MutedSandSage,
    onSecondary = AppMyPhoneColors.MutedSandSageOnSecondary,
    secondaryContainer = AppMyPhoneColors.MutedSandSageContainer,
    onSecondaryContainer = AppMyPhoneColors.MutedSandSageOnContainer,
    tertiary = AppMyPhoneColors.MutedSand,
    onTertiary = AppMyPhoneColors.MutedSandOnTertiary,
    tertiaryContainer = AppMyPhoneColors.MutedSandContainer,
    onTertiaryContainer = AppMyPhoneColors.MutedSandOnContainer,
    background = AppMyPhoneColors.MatteCharcoal,
    onBackground = AppMyPhoneColors.BoneInk,
    surface = AppMyPhoneColors.MatteCharcoal,
    onSurface = AppMyPhoneColors.BoneInk,
    surfaceVariant = AppMyPhoneColors.DeepSlate,
    onSurfaceVariant = AppMyPhoneColors.MutedSlateInk,
    surfaceTint = AppMyPhoneColors.MutedSage,
    surfaceContainerLowest = AppMyPhoneColors.CharcoalLowest,
    surfaceContainerLow = AppMyPhoneColors.CharcoalLow,
    surfaceContainer = AppMyPhoneColors.DeepSlate,
    surfaceContainerHigh = AppMyPhoneColors.DeepSlateHigh,
    surfaceContainerHighest = AppMyPhoneColors.DeepSlateHighest,
    outline = AppMyPhoneColors.DarkOutline,
    outlineVariant = AppMyPhoneColors.DarkOutlineVariant,
    error = AppMyPhoneColors.DarkError,
    onError = AppMyPhoneColors.DarkOnError,
    errorContainer = AppMyPhoneColors.DarkErrorContainer,
    onErrorContainer = AppMyPhoneColors.DarkOnErrorContainer,
    inverseSurface = AppMyPhoneColors.BoneInk,
    inverseOnSurface = AppMyPhoneColors.SoftCharcoalInk,
    inversePrimary = AppMyPhoneColors.CalmSage,
    scrim = Color(0xFF000000),
)
