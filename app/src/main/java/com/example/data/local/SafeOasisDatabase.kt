package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        TrustedContactEntity::class,
        UnlockedCardEntity::class,
        GardenSeedEntity::class,
        EmotionalCheckInEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class SafeOasisDatabase : RoomDatabase() {
    abstract fun oasisDao(): OasisDao

    companion object {
        @Volatile
        private var INSTANCE: SafeOasisDatabase? = null

        fun getInstance(context: Context): SafeOasisDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SafeOasisDatabase::class.java,
                    "safe_oasis_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
