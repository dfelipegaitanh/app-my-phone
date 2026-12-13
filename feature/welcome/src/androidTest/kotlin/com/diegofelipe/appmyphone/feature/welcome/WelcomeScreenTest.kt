package com.diegofelipe.appmyphone.feature.welcome

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import com.diegofelipe.appmyphone.core.designsystem.theme.AppMyPhoneTheme
import org.junit.Rule
import org.junit.Test

class WelcomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun revealedState_displaysGreetingTextsAndAccessibleDescription() {
        composeTestRule.setContent {
            AppMyPhoneTheme {
                WelcomeScreen(uiState = WelcomeUiState(isRevealed = true))
            }
        }

        composeTestRule.onNodeWithText("Bienvenido").assertIsDisplayed()
        composeTestRule.onNodeWithText("LORD Diego Felipe").assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription("Bienvenido LORD Diego Felipe")
            .assertExists()
    }

    @Test
    fun hiddenToRevealedTransition_advancesClockAndDisplaysGreeting() {
        composeTestRule.mainClock.autoAdvance = false
        var uiState by mutableStateOf(WelcomeUiState(isRevealed = false))

        composeTestRule.setContent {
            AppMyPhoneTheme {
                WelcomeScreen(uiState = uiState)
            }
        }

        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule
            .onNodeWithContentDescription("Bienvenido LORD Diego Felipe")
            .assertExists()

        uiState = uiState.copy(isRevealed = true)
        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.mainClock.advanceTimeBy(1_500L)

        composeTestRule.onNodeWithText("Bienvenido").assertIsDisplayed()
        composeTestRule.onNodeWithText("LORD Diego Felipe").assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription("Bienvenido LORD Diego Felipe")
            .assertIsDisplayed()
    }
}
