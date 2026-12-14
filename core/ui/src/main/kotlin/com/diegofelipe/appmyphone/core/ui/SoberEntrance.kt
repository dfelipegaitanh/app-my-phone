package com.diegofelipe.appmyphone.core.ui

import android.content.res.Configuration
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.diegofelipe.appmyphone.core.designsystem.theme.AppMyPhoneTheme
import com.diegofelipe.appmyphone.core.designsystem.theme.AppMyPhoneThemeTokens

/**
 * Sober entrance wrapper that fades content in alongside a subtle vertical rise using
 * [AppMyPhoneThemeTokens.motion] timing and easing.
 *
 * Uses `graphicsLayer` transforms to avoid relayout overhead during the entrance, and renders
 * in its settled state immediately when inspected in static Compose Previews.
 */
@Composable
fun SoberEntrance(
    modifier: Modifier = Modifier,
    visible: Boolean = true,
    staggerIndex: Int = 0,
    delayMillis: Int = staggerIndex.coerceAtLeast(0) * AppMyPhoneThemeTokens.motion.staggerDelayMs,
    durationMillis: Int = AppMyPhoneThemeTokens.motion.soberEnterDurationMs,
    initialOffsetY: Dp = 12.dp,
    content: @Composable () -> Unit,
) {
    val isInspection = LocalInspectionMode.current
    var isRevealed by remember { mutableStateOf(isInspection) }

    LaunchedEffect(visible) {
        isRevealed = visible
    }

    val motion = AppMyPhoneThemeTokens.motion
    val effectiveDelay = if (isRevealed) delayMillis else 0

    val alpha by animateFloatAsState(
        targetValue = if (isRevealed) 1f else 0f,
        animationSpec = tween(
            durationMillis = durationMillis,
            delayMillis = effectiveDelay,
            easing = motion.calmEasing,
        ),
        label = "SoberEntranceAlpha",
    )

    val offsetY by animateDpAsState(
        targetValue = if (isRevealed) 0.dp else initialOffsetY,
        animationSpec = tween(
            durationMillis = durationMillis,
            delayMillis = effectiveDelay,
            easing = motion.calmEasing,
        ),
        label = "SoberEntranceOffsetY",
    )

    Box(
        modifier = modifier.graphicsLayer {
            this.alpha = alpha
            this.translationY = offsetY.toPx()
        },
    ) {
        content()
    }
}

/**
 * Minimalist horizontal divider/accent line that gently expands outward into a calm resting
 * state using [AppMyPhoneThemeTokens.motion].
 */
@Composable
fun MinimalAccentLine(
    modifier: Modifier = Modifier,
    visible: Boolean = true,
    targetWidth: Dp = 48.dp,
    thickness: Dp = 1.5.dp,
    color: Color = MaterialTheme.colorScheme.primary.copy(alpha = 0.65f),
    staggerIndex: Int = 0,
    delayMillis: Int = staggerIndex.coerceAtLeast(0) * AppMyPhoneThemeTokens.motion.staggerDelayMs,
    durationMillis: Int = AppMyPhoneThemeTokens.motion.accentRevealDurationMs,
) {
    val isInspection = LocalInspectionMode.current
    var isRevealed by remember { mutableStateOf(isInspection) }

    LaunchedEffect(visible) {
        isRevealed = visible
    }

    val motion = AppMyPhoneThemeTokens.motion
    val progress by animateFloatAsState(
        targetValue = if (isRevealed) 1f else 0f,
        animationSpec = tween(
            durationMillis = durationMillis,
            delayMillis = if (isRevealed) delayMillis else 0,
            easing = motion.calmEasing,
        ),
        label = "MinimalAccentLineProgress",
    )

    Box(
        modifier = modifier
            .width(targetWidth)
            .height(thickness)
            .graphicsLayer {
                scaleX = progress
                alpha = progress
            }
            .background(color = color, shape = CircleShape),
    )
}

@Preview(name = "SoberEntrance Light", showBackground = true)
@Preview(name = "SoberEntrance Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
private fun SoberEntrancePreview() {
    AppMyPhoneTheme {
        CalmSurface {
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(AppMyPhoneThemeTokens.spacing.lg),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(AppMyPhoneThemeTokens.spacing.md),
            ) {
                SoberEntrance(staggerIndex = 0) {
                    Text(
                        text = "Título sobrio",
                        style = MaterialTheme.typography.headlineMedium,
                    )
                }
                MinimalAccentLine(staggerIndex = 1)
                SoberEntrance(staggerIndex = 2) {
                    Text(
                        text = "Subtítulo tranquilo",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
