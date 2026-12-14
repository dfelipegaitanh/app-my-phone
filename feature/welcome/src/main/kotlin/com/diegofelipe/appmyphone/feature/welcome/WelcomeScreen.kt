package com.diegofelipe.appmyphone.feature.welcome

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.diegofelipe.appmyphone.core.designsystem.theme.AppMyPhoneTheme
import com.diegofelipe.appmyphone.core.designsystem.theme.AppMyPhoneThemeTokens
import com.diegofelipe.appmyphone.core.ui.CalmSurface
import com.diegofelipe.appmyphone.core.ui.MinimalAccentLine
import com.diegofelipe.appmyphone.core.ui.SoberEntrance

/**
 * Stateful route for the Welcome feature, connecting [WelcomeViewModel] to [WelcomeScreen].
 */
@Composable
fun WelcomeRoute(
    modifier: Modifier = Modifier,
    viewModel: WelcomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    WelcomeScreen(
        uiState = uiState,
        modifier = modifier,
    )
}

/**
 * Stateless, minimalist Welcome screen displaying the calm staggered entrance greeting.
 */
@Composable
fun WelcomeScreen(
    uiState: WelcomeUiState,
    modifier: Modifier = Modifier,
) {
    val spacing = AppMyPhoneThemeTokens.spacing

    CalmSurface(modifier = modifier) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(horizontal = spacing.xl, vertical = spacing.xxl)
                .semantics(mergeDescendants = true) {
                    contentDescription = uiState.fullGreeting
                },
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            SoberEntrance(
                visible = uiState.isRevealed,
                staggerIndex = 0,
            ) {
                Text(
                    text = uiState.titlePrefix,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }

            Spacer(modifier = Modifier.height(spacing.sm))

            MinimalAccentLine(
                visible = uiState.isRevealed,
                staggerIndex = 1,
                targetWidth = spacing.xxl,
            )

            Spacer(modifier = Modifier.height(spacing.md))

            SoberEntrance(
                visible = uiState.isRevealed,
                staggerIndex = 2,
            ) {
                Text(
                    text = uiState.recipientName,
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Preview(name = "Welcome Light", showBackground = true)
@Preview(name = "Welcome Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
private fun WelcomeScreenPreview() {
    AppMyPhoneTheme {
        WelcomeScreen(
            uiState = WelcomeUiState(isRevealed = true),
        )
    }
}
