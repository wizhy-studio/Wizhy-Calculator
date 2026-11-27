package com.example.data.preferences

import com.example.domain.financial.CurrencyOption
import com.example.domain.math.AngleMode
import com.example.ui.theme.ThemeMode

/**
 * Immutable user preferences model with approved V1 defaults:
 * Light theme, INR currency, DEG angle mode, Haptics On, 2 decimal places default.
 */
data class UserPreferences(
  val themeMode: ThemeMode = ThemeMode.LIGHT,
  val precision: Int? = 2, // null = Automatic
  val hapticEnabled: Boolean = true,
  val defaultAngleMode: AngleMode = AngleMode.DEG,
  val thousandsSeparators: Boolean = false,
  val currency: CurrencyOption = CurrencyOption.INR,
  val memoryValue: String? = null,
)
