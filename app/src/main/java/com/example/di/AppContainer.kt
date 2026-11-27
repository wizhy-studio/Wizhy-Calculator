package com.example.di

import android.content.Context
import com.example.data.local.WizhyDatabase
import com.example.data.preferences.PreferencesRepository
import com.example.data.repository.HistoryRepository

class AppContainer(context: Context) {
  private val database: WizhyDatabase by lazy { WizhyDatabase.getInstance(context) }
  val historyRepository: HistoryRepository by lazy { HistoryRepository(database.historyDao()) }
  val preferencesRepository: PreferencesRepository by lazy { PreferencesRepository(context) }
}
