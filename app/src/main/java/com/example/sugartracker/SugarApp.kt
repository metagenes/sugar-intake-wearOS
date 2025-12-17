package com.example.sugartracker

import android.app.Application
import com.example.sugartracker.data.SugarDatabase
import com.example.sugartracker.data.SugarRepository

class SugarApp : Application() {
    
    // Manual DI
    val database by lazy { SugarDatabase.getDatabase(this) }
    val repository by lazy { SugarRepository(database.sugarDao()) }
    
    companion object {
        lateinit var instance: SugarApp
            private set
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}
