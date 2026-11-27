package com.example.ui.calculator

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
import androidx.compose.material3.AssistChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.example.ui.components.WizhyGlassCard
import com.example.ui.components.WizhyScreenHeader
import com.example.ui.theme.WizhyDimens

/**
 * Phase 1 foundation view for the Calculate tab.
 * Full Basic and Scientific engines + keypads will be wired in Phases 2 and 3.
 */
@Composable
fun CalculatorFoundationScreen(modifier: Modifier = Modifier) {
  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(WizhyDimens.SpaceLg),
    verticalArrangement = Arrangement.spacedBy(WizhyDimens.SpaceLg),
  ) {
    WizhyScreenHeader(
      title = "Wizhy Calculator",
      subtitle = "Basic & Scientific workspace",
      trailingContent = {
        AssistChip(
          onClick = {},
          label = { Text("DEG", style = MaterialTheme.typography.labelMedium) },
        )
      },
    )

    WizhyGlassCard(modifier = Modifier.fillMaxWidth()) {
      Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.End) {
        Text(
          text = "Ready for Phase 2 Engine",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.End,
        )
        Spacer(modifier = Modifier.height(WizhyDimens.SpaceSm))
        Text(
          text = "0",
          style = MaterialTheme.typography.displayLarge,
          color = MaterialTheme.colorScheme.onSurface,
          textAlign = TextAlign.End,
        )
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(WizhyDimens.SpaceSm),
    ) {
      Text(
        text = "Mode: Basic (Default) • Expandable Scientific keypad scheduled in Phase 3.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
