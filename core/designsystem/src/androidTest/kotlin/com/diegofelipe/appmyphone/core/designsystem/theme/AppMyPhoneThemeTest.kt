package com.diegofelipe.appmyphone.core.designsystem.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class AppMyPhoneThemeTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun lightTheme_appliesLightColorSchemeAndExposesTokens() {
        var observedColorScheme: ColorScheme? = null
        var observedSpacing: AppSpacing? = null
        var observedMotion: AppMotion? = null

        composeTestRule.setContent {
            AppMyPhoneTheme(darkTheme = false) {
                observedColorScheme = MaterialTheme.colorScheme
                observedSpacing = AppMyPhoneThemeTokens.spacing
                observedMotion = AppMyPhoneThemeTokens.motion
                Text(text = "Light Theme Content")
            }
        }

        composeTestRule.onNodeWithText("Light Theme Content").assertIsDisplayed()
        composeTestRule.runOnIdle {
            assertEquals(LightColorScheme.background, observedColorScheme?.background)
            assertEquals(LightColorScheme.onBackground, observedColorScheme?.onBackground)
            assertEquals(LightColorScheme.primary, observedColorScheme?.primary)
            assertEquals(AppMyPhoneColors.WarmStone, observedColorScheme?.background)
            assertEquals(AppSpacing(), observedSpacing)
            assertEquals(AppMotion(), observedMotion)
        }
    }

    @Test
    fun darkTheme_appliesDarkColorSchemeAndExposesTokens() {
        var observedColorScheme: ColorScheme? = null
        var observedSpacing: AppSpacing? = null
        var observedMotion: AppMotion? = null

        composeTestRule.setContent {
            AppMyPhoneTheme(darkTheme = true) {
                observedColorScheme = MaterialTheme.colorScheme
                observedSpacing = AppMyPhoneThemeTokens.spacing
                observedMotion = AppMyPhoneThemeTokens.motion
                Text(text = "Dark Theme Content")
            }
        }

        composeTestRule.onNodeWithText("Dark Theme Content").assertIsDisplayed()
        composeTestRule.runOnIdle {
            assertEquals(DarkColorScheme.background, observedColorScheme?.background)
            assertEquals(DarkColorScheme.onBackground, observedColorScheme?.onBackground)
            assertEquals(DarkColorScheme.primary, observedColorScheme?.primary)
            assertEquals(AppMyPhoneColors.MatteCharcoal, observedColorScheme?.background)
            assertEquals(AppSpacing(), observedSpacing)
            assertEquals(AppMotion(), observedMotion)
        }
    }
}
