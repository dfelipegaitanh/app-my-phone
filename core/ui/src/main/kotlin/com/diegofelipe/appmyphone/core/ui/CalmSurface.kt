package com.diegofelipe.appmyphone.core.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.diegofelipe.appmyphone.core.designsystem.theme.AppMyPhoneTheme

/**
 * Full-screen minimalist container backed by [MaterialTheme.colorScheme.background] with
 * clean edge-to-edge inset handling.
 *
 * The outer [Surface] fills the entire window behind system bars so the transition from the
 * system launch background remains seamless, while the inner [Box] applies [contentWindowInsets]
 * to keep screen content safely within drawable bounds.
 */
@Composable
fun CalmSurface(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.background,
    contentColor: Color = MaterialTheme.colorScheme.onBackground,
    contentWindowInsets: WindowInsets = WindowInsets.safeDrawing,
    content: @Composable BoxScope.() -> Unit,
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = color,
        contentColor = contentColor,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(contentWindowInsets),
            content = content,
        )
    }
}

@Preview(name = "CalmSurface Light", showBackground = true)
@Preview(name = "CalmSurface Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
private fun CalmSurfacePreview() {
    AppMyPhoneTheme {
        CalmSurface {
            Text(
                text = "CalmSurface",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.Center),
            )
        }
    }
}
