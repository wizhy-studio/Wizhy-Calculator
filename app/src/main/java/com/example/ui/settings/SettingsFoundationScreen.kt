package com.example.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.ui.components.WizhyGlassCard
import com.example.ui.components.WizhyScreenHeader
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.WizhyDimens

@Composable
fun SettingsFoundationScreen(
  themeMode: ThemeMode,
  onThemeModeChange: (ThemeMode) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(WizhyDimens.SpaceLg),
    verticalArrangement = Arrangement.spacedBy(WizhyDimens.SpaceLg),
  ) {
    WizhyScreenHeader(
      title = "Settings",
      subtitle = "Appearance, precision, and offline preferences",
    )

    WizhyGlassCard(modifier = Modifier.fillMaxWidth()) {
      Text(
        text = "Appearance",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Spacer(modifier = Modifier.height(WizhyDimens.SpaceXs))
      Text(
        text = "Light theme is the default. Choose Light, Dark, or follow System.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Spacer(modifier = Modifier.height(WizhyDimens.SpaceMd))
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(WizhyDimens.SpaceSm),
      ) {
        ThemeMode.entries.forEach { mode ->
          val selected = mode == themeMode
          FilterChip(
            selected = selected,
            onClick = { onThemeModeChange(mode) },
            label = { Text(mode.label, style = MaterialTheme.typography.labelLarge) },
            colors =
              FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.primary,
                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
              ),
          )
        }
      }
    }

    WizhyGlassCard(modifier = Modifier.fillMaxWidth()) {
      Text(
        text = "Wizhy Calculator V1",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Spacer(modifier = Modifier.height(WizhyDimens.SpaceXs))
      Text(
        text =
          "100% offline-first by Wizhy Studio • Default currency: INR (₹) • Default angle: DEG • DataStore persistence scheduled in Phase 6.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
