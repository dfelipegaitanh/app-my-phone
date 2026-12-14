package com.diegofelipe.appmyphone.feature.welcome

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WelcomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun initialState_beforeAdvancingVirtualTime_isNotRevealedAndHasFullGreeting() = runTest {
        val viewModel = WelcomeViewModel()

        val initialState = viewModel.uiState.value
        assertFalse(initialState.isRevealed)
        assertEquals("Bienvenido LORD Diego Felipe", initialState.fullGreeting)
    }

    @Test
    fun revealDelay_doesNotTriggerBefore120msAndTriggersAt120ms() = runTest {
        val viewModel = WelcomeViewModel()

        advanceTimeBy(119L)
        runCurrent()
        assertFalse(viewModel.uiState.value.isRevealed)

        advanceTimeBy(1L)
        runCurrent()
        assertTrue(viewModel.uiState.value.isRevealed)
        assertEquals("Bienvenido LORD Diego Felipe", viewModel.uiState.value.fullGreeting)
    }

    @Test
    fun advanceUntilIdle_updatesIsRevealedToTrue() = runTest {
        val viewModel = WelcomeViewModel()

        assertFalse(viewModel.uiState.value.isRevealed)

        advanceUntilIdle()

        assertTrue(viewModel.uiState.value.isRevealed)
        assertEquals("Bienvenido", viewModel.uiState.value.titlePrefix)
        assertEquals("LORD Diego Felipe", viewModel.uiState.value.recipientName)
        assertEquals("Bienvenido LORD Diego Felipe", viewModel.uiState.value.fullGreeting)
    }
}
