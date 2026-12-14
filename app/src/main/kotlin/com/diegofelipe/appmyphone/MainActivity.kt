package com.diegofelipe.appmyphone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.diegofelipe.appmyphone.core.designsystem.theme.AppMyPhoneTheme
import com.diegofelipe.appmyphone.feature.welcome.WelcomeRoute
import dagger.hilt.android.AndroidEntryPoint

/**
 * Single-activity entry point rendering the edge-to-edge Compose UI tree.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppMyPhoneTheme {
                WelcomeRoute()
            }
        }
    }
}
