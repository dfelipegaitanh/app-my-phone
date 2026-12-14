package com.diegofelipe.appmyphone.feature.welcome

import androidx.compose.runtime.Immutable

/**
 * Immutable UI state for the Welcome screen.
 */
@Immutable
data class WelcomeUiState(
    val titlePrefix: String = "Bienvenido",
    val recipientName: String = "LORD Diego Felipe",
    val isRevealed: Boolean = false,
) {
    /**
     * Full combined greeting used for accessibility announcements and semantic description.
     */
    val fullGreeting: String
        get() = "$titlePrefix $recipientName"
}
