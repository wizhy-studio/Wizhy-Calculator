package com.example.ui.tools

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Build
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.ui.components.EmptyStateView
import com.example.ui.components.WizhyScreenHeader
import com.example.ui.theme.WizhyDimens

@Composable
fun ToolsFoundationScreen(modifier: Modifier = Modifier) {
  Column(
    modifier = modifier.fillMaxSize().padding(WizhyDimens.SpaceLg),
    verticalArrangement = Arrangement.spacedBy(WizhyDimens.SpaceLg),
  ) {
    WizhyScreenHeader(
      title = "Tools",
      subtitle = "Percentage & Financial calculators (INR ₹)",
    )
    EmptyStateView(
      icon = Icons.Outlined.Build,
      title = "Percentage & Financial Suite",
      description =
        "Percentage utilities plus Discount, Tip, Profit/Loss, Simple Interest, and reducing-balance EMI calculators will be implemented in Phase 4.",
    )
  }
}
