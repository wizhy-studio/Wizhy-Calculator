package com.example.data.repository

import com.example.data.local.CalculationType
import com.example.data.local.HistoryDao
import com.example.data.local.HistoryEntity
import kotlinx.coroutines.flow.Flow

class HistoryRepository(private val dao: HistoryDao) {
  val historyItems: Flow<List<HistoryEntity>> = dao.observeAll()

  suspend fun record(
    type: CalculationType,
    expression: String,
    result: String,
    metadata: String = "",
  ) {
    dao.insert(
      HistoryEntity(
        type = type.name,
        expression = expression,
        result = result,
        timestampMillis = System.currentTimeMillis(),
        metadata = metadata,
      ),
    )
  }

  suspend fun deleteItem(id: Long) {
    dao.deleteById(id)
  }

  suspend fun clearAll() {
    dao.clearAll()
  }
}
