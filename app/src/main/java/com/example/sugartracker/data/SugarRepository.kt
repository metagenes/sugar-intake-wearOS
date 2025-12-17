package com.example.sugartracker.data

import kotlinx.coroutines.flow.Flow
import java.util.Calendar

class SugarRepository(private val sugarDao: SugarDao) {

    val allEntries: Flow<List<SugarEntry>> = sugarDao.getAllEntries()

    suspend fun addSugar(amount: Int) {
        val entry = SugarEntry(amount = amount, timestamp = System.currentTimeMillis())
        sugarDao.insert(entry)
    }

    fun getEntriesForToday(): Flow<List<SugarEntry>> {
        val (start, end) = getDayRange(System.currentTimeMillis())
        return sugarDao.getEntriesInRange(start, end)
    }
    
    // For trends
    fun getEntriesForRange(start: Long, end: Long): Flow<List<SugarEntry>> {
        return sugarDao.getEntriesInRange(start, end)
    }

    suspend fun deleteEntry(entry: SugarEntry) {
        sugarDao.delete(entry)
    }

    private fun getDayRange(timestamp: Long): Pair<Long, Long> {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = timestamp
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        val start = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_YEAR, 1)
        val end = calendar.timeInMillis
        return start to end
    }
}
