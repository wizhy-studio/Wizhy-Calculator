package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.preferences.UserPreferences
import com.example.ui.navigation.WizhyAppShell
import com.example.ui.theme.WizhyTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    val container = (application as WizhyApplication).container

    setContent {
      val prefs by
        container.preferencesRepository.preferences.collectAsStateWithLifecycle(
          initialValue = UserPreferences(),
        )
      WizhyTheme(themeMode = prefs.themeMode) {
        WizhyAppShell(appContainer = container)
      }
    }
  }
}
