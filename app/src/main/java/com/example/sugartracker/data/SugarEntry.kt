package com.example.sugartracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sugar_entries")
data class SugarEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val amount: Int, // in grams
    val timestamp: Long // epoch millis
)
