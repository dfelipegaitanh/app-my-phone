package com.diegofelipe.appmyphone.feature.welcome

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class WelcomeUiStateTest {

    @Test
    fun defaultState_hasExpectedGreetingAndIsInitiallyHidden() {
        val state = WelcomeUiState()

        assertEquals("Bienvenido", state.titlePrefix)
        assertEquals("LORD Diego Felipe", state.recipientName)
        assertFalse(state.isRevealed)
        assertEquals("Bienvenido LORD Diego Felipe", state.fullGreeting)
    }

    @Test
    fun fullGreeting_combinesTitlePrefixAndRecipientName() {
        val state = WelcomeUiState(
            titlePrefix = "Hola",
            recipientName = "Diego",
            isRevealed = true,
        )

        assertEquals("Hola Diego", state.fullGreeting)
    }
}
