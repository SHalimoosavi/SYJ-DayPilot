package com.sayanjali.daypilot.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.sayanjali.daypilot.data.local.dao.TaskDao
import com.sayanjali.daypilot.data.local.entity.TaskEntity

@Database(
    entities = [TaskEntity::class],
    version = 1,
    exportSchema = true
)
abstract class DayPilotDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao

    companion object {
        @Volatile
        private var INSTANCE: DayPilotDatabase? = null

        fun getInstance(context: Context): DayPilotDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    DayPilotDatabase::class.java,
                    "daypilot.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}