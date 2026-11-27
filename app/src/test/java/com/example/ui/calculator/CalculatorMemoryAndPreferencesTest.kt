package com.example.ui.calculator

import com.example.data.local.CalculationType
import com.example.data.preferences.UserPreferences
import com.example.domain.financial.CurrencyOption
import com.example.domain.math.AngleMode
import com.example.ui.theme.ThemeMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CalculatorMemoryAndPreferencesTest {
  @Test
  fun memoryOperationsStoreRecallAddSubtractAndClear() {
    val vm = CalculatorViewModel()
    vm.onDigit("1")
    vm.onDigit("0")
    vm.onEquals()
    vm.onMemoryStore()
    assertEquals("10", vm.uiState.value.memoryValue)

    vm.onClear()
    vm.onDigit("5")
    vm.onEquals()
    vm.onMemoryAdd()
    assertEquals("15", vm.uiState.value.memoryValue)

    vm.onClear()
    vm.onDigit("3")
    vm.onEquals()
    vm.onMemorySubtract()
    assertEquals("12", vm.uiState.value.memoryValue)

    vm.onClear()
    vm.onMemoryRecall()
    assertEquals("12", vm.uiState.value.expression)

    vm.onMemoryClear()
    assertNull(vm.uiState.value.memoryValue)
  }

  @Test
  fun userPreferencesDefaultsMatchApprovedSpec() {
    val defaults = UserPreferences()
    assertEquals(ThemeMode.LIGHT, defaults.themeMode)
    assertEquals(CurrencyOption.INR, defaults.currency)
    assertEquals(AngleMode.DEG, defaults.defaultAngleMode)
    assertTrue(defaults.hapticEnabled)
    assertEquals(2, defaults.precision)
    assertNull(defaults.memoryValue)
    assertEquals(5, CalculationType.entries.size)
  }
}
