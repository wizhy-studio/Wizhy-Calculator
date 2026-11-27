package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.ui.navigation.WizhyAppShell
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.WizhyTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      var themeMode by rememberSaveable { mutableStateOf(ThemeMode.LIGHT) }
      WizhyTheme(themeMode = themeMode) {
        WizhyAppShell(
          themeMode = themeMode,
          onThemeModeChange = { themeMode = it },
        )
      }
    }
  }
}
