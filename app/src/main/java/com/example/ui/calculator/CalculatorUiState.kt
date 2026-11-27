package com.example.ui.calculator

import androidx.compose.runtime.Immutable
import com.example.domain.math.AngleMode

@Immutable
data class CalculatorUiState(
  val expression: String = "",
  val resultDisplay: String = "0",
  val previewResult: String = "",
  val errorMessage: String? = null,
  val isJustEvaluated: Boolean = false,
  val isScientificExpanded: Boolean = false,
  val angleMode: AngleMode = AngleMode.DEG,
)
