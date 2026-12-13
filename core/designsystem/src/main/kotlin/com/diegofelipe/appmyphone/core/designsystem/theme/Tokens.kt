package com.diegofelipe.appmyphone.core.designsystem.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Decelerated, calm easing curve that settles without bounce or abrupt stops.
 */
val CalmEasing: Easing = CubicBezierEasing(0.22f, 1f, 0.36f, 1f)

/**
 * Immutable spacing scale for consistent minimalist layout rhythm.
 */
@Immutable
data class AppSpacing(
    val xs: Dp = 4.dp,
    val sm: Dp = 8.dp,
    val md: Dp = 16.dp,
    val lg: Dp = 24.dp,
    val xl: Dp = 32.dp,
    val xxl: Dp = 48.dp,
)

/**
 * Immutable motion tokens defining sober entrance durations, stagger intervals,
 * and calm easing curves.
 */
@Immutable
data class AppMotion(
    val soberEnterDurationMs: Int = 900,
    val accentRevealDurationMs: Int = 700,
    val staggerDelayMs: Int = 180,
    val calmEasing: Easing = CalmEasing,
)

/**
 * Soft, understated corner shapes for surfaces and containers.
 */
val AppMyPhoneShapes: Shapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

/**
 * CompositionLocal providing [AppSpacing] tokens throughout the UI tree.
 */
val LocalAppSpacing = staticCompositionLocalOf { AppSpacing() }

/**
 * CompositionLocal providing [AppMotion] tokens throughout the UI tree.
 */
val LocalAppMotion = staticCompositionLocalOf { AppMotion() }
