package com.example.ui.converter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.ui.components.EmptyStateView
import com.example.ui.components.WizhyScreenHeader
import com.example.ui.theme.WizhyDimens

@Composable
fun ConverterFoundationScreen(modifier: Modifier = Modifier) {
  Column(
    modifier = modifier.fillMaxSize().padding(WizhyDimens.SpaceLg),
    verticalArrangement = Arrangement.spacedBy(WizhyDimens.SpaceLg),
  ) {
    WizhyScreenHeader(
      title = "Unit Converter",
      subtitle = "13 offline conversion categories",
    )
    EmptyStateView(
      icon = Icons.Outlined.SwapHoriz,
      title = "Unit Converter Foundation",
      description =
        "Length, Weight, Temperature, Area, Volume, Speed, Time, Data Storage, Energy, Pressure, Power, Angle, and Fuel Economy will be implemented in Phase 5.",
    )
  }
}
