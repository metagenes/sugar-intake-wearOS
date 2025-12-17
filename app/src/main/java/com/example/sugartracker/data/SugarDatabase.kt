package com.example.sugartracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [SugarEntry::class], version = 1, exportSchema = false)
abstract class SugarDatabase : RoomDatabase() {
    abstract fun sugarDao(): SugarDao

    companion object {
        @Volatile
        private var Instance: SugarDatabase? = null

        fun getDatabase(context: Context): SugarDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, SugarDatabase::class.java, "sugar_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
