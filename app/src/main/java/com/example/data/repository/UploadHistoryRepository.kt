package com.example.data.repository

import com.example.data.dao.UploadHistoryDao
import com.example.data.entity.UploadHistoryEntity
import kotlinx.coroutines.flow.Flow

class UploadHistoryRepository(private val dao: UploadHistoryDao) {
    val allHistory: Flow<List<UploadHistoryEntity>> = dao.getAllHistory()

    fun getHistoryByType(type: String): Flow<List<UploadHistoryEntity>> = dao.getHistoryByType(type)

    suspend fun insert(item: UploadHistoryEntity): Long = dao.insertHistory(item)

    suspend fun deleteById(id: Long) = dao.deleteHistoryById(id)

    suspend fun clearAll() = dao.clearAllHistory()
}
