package com.diegofelipe.appmyphone.core.designsystem.theme

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DesignSystemTokensTest {

    @Test
    fun appSpacing_hasExpectedScaleAndMonotonicOrder() {
        val spacing = AppSpacing()

        assertEquals(4.dp, spacing.xs)
        assertEquals(8.dp, spacing.sm)
        assertEquals(16.dp, spacing.md)
        assertEquals(24.dp, spacing.lg)
        assertEquals(32.dp, spacing.xl)
        assertEquals(48.dp, spacing.xxl)

        assertTrue(spacing.xs > 0.dp)
        assertTrue(spacing.xs < spacing.sm)
        assertTrue(spacing.sm < spacing.md)
        assertTrue(spacing.md < spacing.lg)
        assertTrue(spacing.lg < spacing.xl)
        assertTrue(spacing.xl < spacing.xxl)
    }

    @Test
    fun appMotion_hasPositiveDurationsAndCalmEasingBounds() {
        val motion = AppMotion()

        assertEquals(900, motion.soberEnterDurationMs)
        assertEquals(700, motion.accentRevealDurationMs)
        assertEquals(180, motion.staggerDelayMs)
        assertTrue(motion.soberEnterDurationMs > 0)
        assertTrue(motion.accentRevealDurationMs > 0)
        assertTrue(motion.staggerDelayMs > 0)
        assertEquals(CalmEasing, motion.calmEasing)
        assertEquals(0f, motion.calmEasing.transform(0f), 0.001f)
        assertEquals(1f, motion.calmEasing.transform(1f), 0.001f)
    }

    @Test
    fun lightColorScheme_matchesTokensAndMaintainsForegroundBackgroundContrast() {
        assertEquals(AppMyPhoneColors.WarmStone, LightColorScheme.background)
        assertEquals(AppMyPhoneColors.SoftCharcoalInk, LightColorScheme.onBackground)
        assertEquals(AppMyPhoneColors.WarmStone, LightColorScheme.surface)
        assertEquals(AppMyPhoneColors.CalmSage, LightColorScheme.primary)

        assertNotEquals(LightColorScheme.background, LightColorScheme.onBackground)
        assertNotEquals(LightColorScheme.surface, LightColorScheme.onSurface)
        assertNotEquals(LightColorScheme.primary, LightColorScheme.onPrimary)
        assertNotEquals(LightColorScheme.error, LightColorScheme.onError)
    }

    @Test
    fun darkColorScheme_matchesTokensAndMaintainsForegroundBackgroundContrast() {
        assertEquals(AppMyPhoneColors.MatteCharcoal, DarkColorScheme.background)
        assertEquals(AppMyPhoneColors.BoneInk, DarkColorScheme.onBackground)
        assertEquals(AppMyPhoneColors.MatteCharcoal, DarkColorScheme.surface)
        assertEquals(AppMyPhoneColors.MutedSage, DarkColorScheme.primary)

        assertNotEquals(DarkColorScheme.background, DarkColorScheme.onBackground)
        assertNotEquals(DarkColorScheme.surface, DarkColorScheme.onSurface)
        assertNotEquals(DarkColorScheme.primary, DarkColorScheme.onPrimary)
        assertNotEquals(DarkColorScheme.error, DarkColorScheme.onError)
        assertNotEquals(LightColorScheme.background, DarkColorScheme.background)
    }
}
