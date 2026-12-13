package com.diegofelipe.appmyphone.core.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import com.diegofelipe.appmyphone.core.designsystem.theme.AppMotion
import com.diegofelipe.appmyphone.core.designsystem.theme.AppMyPhoneTheme
import org.junit.Rule
import org.junit.Test

class CoreUiComponentsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calmSurface_rendersChildContent() {
        composeTestRule.setContent {
            AppMyPhoneTheme {
                CalmSurface {
                    Text(text = "Contenido sereno")
                }
            }
        }

        composeTestRule.onNodeWithText("Contenido sereno").assertIsDisplayed()
    }

    @Test
    fun soberEntrance_transitionsFromHiddenToVisibleWhenClockAdvances() {
        composeTestRule.mainClock.autoAdvance = false
        var visible by mutableStateOf(false)

        composeTestRule.setContent {
            AppMyPhoneTheme {
                SoberEntrance(
                    visible = visible,
                    delayMillis = 0,
                    durationMillis = 500,
                ) {
                    Text(text = "Entrada sobria")
                }
            }
        }

        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.onNodeWithText("Entrada sobria").assertExists()

        visible = true
        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.mainClock.advanceTimeBy(600L)

        composeTestRule.onNodeWithText("Entrada sobria").assertIsDisplayed()
    }

    @Test
    fun soberEntrance_defaultVisible_settlesAfterMotionDuration() {
        composeTestRule.mainClock.autoAdvance = false
        val motion = AppMotion()

        composeTestRule.setContent {
            AppMyPhoneTheme {
                SoberEntrance(staggerIndex = 0) {
                    Text(text = "Entrada por defecto")
                }
            }
        }

        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.mainClock.advanceTimeBy(motion.soberEnterDurationMs.toLong() + 100L)

        composeTestRule.onNodeWithText("Entrada por defecto").assertIsDisplayed()
    }

    @Test
    fun minimalAccentLine_rendersAndSettlesWithTestTag() {
        composeTestRule.mainClock.autoAdvance = false
        val motion = AppMotion()
        var visible by mutableStateOf(false)

        composeTestRule.setContent {
            AppMyPhoneTheme {
                MinimalAccentLine(
                    visible = visible,
                    modifier = Modifier.testTag("minimal_accent_line"),
                )
            }
        }

        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.onNodeWithTag("minimal_accent_line").assertExists()

        visible = true
        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.mainClock.advanceTimeBy(motion.accentRevealDurationMs.toLong() + 100L)

        composeTestRule.onNodeWithTag("minimal_accent_line").assertIsDisplayed()
    }
}
