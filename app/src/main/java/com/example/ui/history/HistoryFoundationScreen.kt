package com.example.ui.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.ui.components.EmptyStateView
import com.example.ui.components.WizhyScreenHeader
import com.example.ui.theme.WizhyDimens

@Composable
fun HistoryFoundationScreen(modifier: Modifier = Modifier) {
  Column(
    modifier = modifier.fillMaxSize().padding(WizhyDimens.SpaceLg),
    verticalArrangement = Arrangement.spacedBy(WizhyDimens.SpaceLg),
  ) {
    WizhyScreenHeader(
      title = "History",
      subtitle = "Persistent offline calculation log",
    )
    EmptyStateView(
      icon = Icons.Outlined.History,
      title = "No calculations yet",
      description =
        "Room-backed calculation history across Basic, Scientific, Percentage, Converter, and Financial tools will be implemented in Phase 6.",
    )
  }
}
