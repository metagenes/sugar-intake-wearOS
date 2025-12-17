package com.example.sugartracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SugarDao {
    @Insert
    suspend fun insert(entry: SugarEntry)

    @Query("SELECT * FROM sugar_entries ORDER BY timestamp DESC")
    fun getAllEntries(): Flow<List<SugarEntry>>

    @Query("SELECT * FROM sugar_entries WHERE timestamp >= :startTime AND timestamp < :endTime ORDER BY timestamp DESC")
    fun getEntriesInRange(startTime: Long, endTime: Long): Flow<List<SugarEntry>>
    
    @Query("DELETE FROM sugar_entries")
    suspend fun deleteAll()

    @androidx.room.Delete
    suspend fun delete(entry: SugarEntry)
}
