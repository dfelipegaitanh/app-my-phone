package com.diegofelipe.appmyphone.feature.welcome

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel driving the unidirectional state flow of the Welcome screen.
 *
 * Waits briefly after initialization so the initial window surface renders calmly before
 * triggering the staggered entrance transition.
 */
@HiltViewModel
class WelcomeViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(WelcomeUiState())
    val uiState: StateFlow<WelcomeUiState> = _uiState.asStateFlow()

    init {
        revealGreeting()
    }

    private fun revealGreeting() {
        viewModelScope.launch {
            delay(INITIAL_REVEAL_DELAY_MS)
            _uiState.update { current -> current.copy(isRevealed = true) }
        }
    }

    private companion object {
        const val INITIAL_REVEAL_DELAY_MS = 120L
    }
}
