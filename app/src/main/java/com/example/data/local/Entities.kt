package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trusted_contacts")
data class TrustedContactEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val relationship: String,
    val phoneNumber: String,
    val colorTagHex: Long = 0xFF8FA880
)

@Entity(tableName = "unlocked_cards")
data class UnlockedCardEntity(
    @PrimaryKey val cardId: String,
    val category: String,
    val title: String,
    val message: String,
    val sourceLabel: String,
    val unlockedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "garden_seeds")
data class GardenSeedEntity(
    @PrimaryKey val strengthId: String,
    val strengthName: String,
    val description: String,
    val waterCount: Int = 0,
    val isPlanted: Boolean = false,
    val plantedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "emotional_checkins")
data class EmotionalCheckInEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val islandId: String,
    val feelingLabel: String,
    val bodyZone: String,
    val note: String,
    val createdAt: Long = System.currentTimeMillis()
)
