package com.diegofelipe.appmyphone

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application entry point enabling Hilt dependency injection across all modules.
 */
@HiltAndroidApp
class AppMyPhoneApplication : Application()
