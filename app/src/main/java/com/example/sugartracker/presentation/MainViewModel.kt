package com.example.sugartracker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.sugartracker.SugarApp
import com.example.sugartracker.data.SugarEntry
import com.example.sugartracker.data.SugarRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

class MainViewModel(private val repository: SugarRepository) : ViewModel() {

    // All entries source of truth
    val allEntries: StateFlow<List<SugarEntry>> = repository.allEntries
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Derived StateFlow for Today's Total
    val todayTotal: StateFlow<Int> = allEntries.map { list ->
        val startOfDay = getStartOfDay(System.currentTimeMillis())
        list.filter { it.timestamp >= startOfDay }.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    // Derived StateFlow for Weekly Stats
    val weeklyStats: StateFlow<List<Pair<String, Int>>> = allEntries.map { list ->
        calculateWeeklyStats(list)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Derived StateFlow for Monthly Total
    val monthlyTotal: StateFlow<Int> = allEntries.map { list ->
        calculateMonthlyTotal(list)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    fun addSugar(amount: Int) {
        viewModelScope.launch {
            repository.addSugar(amount)
        }
    }

    fun deleteEntry(entry: SugarEntry) {
        viewModelScope.launch {
            repository.deleteEntry(entry)
        }
    }
    
    private fun getStartOfDay(timestamp: Long): Long {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = timestamp
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }
    
    private fun calculateWeeklyStats(entries: List<SugarEntry>): List<Pair<String, Int>> {
        val result = mutableListOf<Pair<String, Int>>()
        val calendar = Calendar.getInstance()
        
        // Reset to today start
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        
        // Go back 6 days
        calendar.add(Calendar.DAY_OF_YEAR, -6)
        
        val dateFormat = java.text.SimpleDateFormat("EEE", java.util.Locale.getDefault())

        for (i in 0..6) {
            val start = calendar.timeInMillis
            calendar.add(Calendar.DAY_OF_YEAR, 1)
            val end = calendar.timeInMillis
            
            val daySum = entries.filter { it.timestamp in start until end }.sumOf { it.amount }
            val dayName = dateFormat.format(start)
            result.add(dayName to daySum)
        }
        return result
    }
    
    private fun calculateMonthlyTotal(entries: List<SugarEntry>): Int {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.DAY_OF_MONTH, 1)
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        val start = calendar.timeInMillis
        return entries.filter { it.timestamp >= start }.sumOf { it.amount }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SugarApp)
                val repository = application.repository
                MainViewModel(repository)
            }
        }
    }
}
