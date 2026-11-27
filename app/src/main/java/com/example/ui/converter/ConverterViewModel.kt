package com.example.ui.converter

import androidx.lifecycle.ViewModel
import com.example.domain.converter.ConversionResult
import com.example.domain.converter.UnitCategory
import com.example.domain.converter.UnitConverterEngine
import com.example.domain.converter.UnitDef
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ConverterViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(recalculate(ConverterUiState()))
  val uiState: StateFlow<ConverterUiState> = _uiState.asStateFlow()

  fun selectCategory(category: UnitCategory) {
    val units = UnitConverterEngine.unitsFor(category)
    val defaultSource = units.first()
    val defaultTarget = units.getOrElse(1) { units.first() }
    _uiState.update {
      recalculate(
        it.copy(
          category = category,
          availableUnits = units,
          sourceUnit = defaultSource,
          targetUnit = defaultTarget,
        ),
      )
    }
  }

  fun updateInput(text: String) {
    _uiState.update { recalculate(it.copy(inputText = text)) }
  }

  fun clearInput() {
    _uiState.update { recalculate(it.copy(inputText = "")) }
  }

  fun selectSourceUnit(unit: UnitDef) {
    _uiState.update { recalculate(it.copy(sourceUnit = unit)) }
  }

  fun selectTargetUnit(unit: UnitDef) {
    _uiState.update { recalculate(it.copy(targetUnit = unit)) }
  }

  fun swapUnits() {
    _uiState.update {
      recalculate(it.copy(sourceUnit = it.targetUnit, targetUnit = it.sourceUnit))
    }
  }

  fun setPrecision(precision: Int?) {
    _uiState.update { recalculate(it.copy(precision = precision)) }
  }

  private fun recalculate(state: ConverterUiState): ConverterUiState {
    val trimmed = state.inputText.trim()
    if (trimmed.isEmpty()) {
      return state.copy(resultText = "0", summaryText = "", errorMessage = null)
    }
    val value = trimmed.toBigDecimalOrNull()
    if (value == null) {
      return state.copy(resultText = "—", summaryText = "", errorMessage = "Enter a valid number")
    }
    return when (
      val res =
        UnitConverterEngine.convert(
          value = value,
          from = state.sourceUnit,
          to = state.targetUnit,
          precision = state.precision,
        )
    ) {
      is ConversionResult.Success ->
        state.copy(
          resultText = res.formatted,
          summaryText = res.summary,
          errorMessage = null,
        )
      is ConversionResult.Error ->
        state.copy(
          resultText = "—",
          summaryText = "",
          errorMessage = res.message,
        )
    }
  }
}
