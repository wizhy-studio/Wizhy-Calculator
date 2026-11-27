package com.example.ui.calculator

import androidx.compose.runtime.Immutable

@Immutable
data class CalculatorUiState(
  val expression: String = "",
  val resultDisplay: String = "0",
  val previewResult: String = "",
  val errorMessage: String? = null,
  val isJustEvaluated: Boolean = false,
)
