package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.entity.UploadHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UploadHistoryDao {

    @Query("SELECT * FROM upload_history ORDER BY timestamp DESC")
    fun getAllHistory(): Flow<List<UploadHistoryEntity>>

    @Query("SELECT * FROM upload_history WHERE mediaType = :type ORDER BY timestamp DESC")
    fun getHistoryByType(type: String): Flow<List<UploadHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(item: UploadHistoryEntity): Long

    @Query("DELETE FROM upload_history WHERE id = :id")
    suspend fun deleteHistoryById(id: Long)

    @Query("DELETE FROM upload_history")
    suspend fun clearAllHistory()
}
