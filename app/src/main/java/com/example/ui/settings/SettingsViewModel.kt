package com.example.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.preferences.PreferencesRepository
import com.example.data.preferences.UserPreferences
import com.example.data.repository.HistoryRepository
import com.example.domain.financial.CurrencyOption
import com.example.domain.math.AngleMode
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
  private val preferencesRepository: PreferencesRepository,
  private val historyRepository: HistoryRepository,
) : ViewModel() {
  val preferences: StateFlow<UserPreferences> =
    preferencesRepository.preferences.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = UserPreferences(),
    )

  fun setThemeMode(mode: ThemeMode) {
    viewModelScope.launch { preferencesRepository.setThemeMode(mode) }
  }

  fun setPrecision(precision: Int?) {
    viewModelScope.launch { preferencesRepository.setPrecision(precision) }
  }

  fun setHapticEnabled(enabled: Boolean) {
    viewModelScope.launch { preferencesRepository.setHapticEnabled(enabled) }
  }

  fun setDefaultAngleMode(mode: AngleMode) {
    viewModelScope.launch { preferencesRepository.setDefaultAngleMode(mode) }
  }

  fun setThousandsSeparators(enabled: Boolean) {
    viewModelScope.launch { preferencesRepository.setThousandsSeparators(enabled) }
  }

  fun setCurrency(currency: CurrencyOption) {
    viewModelScope.launch { preferencesRepository.setCurrency(currency) }
  }

  fun clearHistory() {
    viewModelScope.launch { historyRepository.clearAll() }
  }

  companion object {
    fun provideFactory(
      preferencesRepository: PreferencesRepository,
      historyRepository: HistoryRepository,
    ): ViewModelProvider.Factory =
      object : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
          return SettingsViewModel(preferencesRepository, historyRepository) as T
        }
      }
  }
}
