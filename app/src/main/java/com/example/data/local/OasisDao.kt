package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface OasisDao {
    // Trusted Contacts (Circle of Trust)
    @Query("SELECT * FROM trusted_contacts ORDER BY id ASC")
    fun observeTrustedContacts(): Flow<List<TrustedContactEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrustedContact(contact: TrustedContactEntity)

    @Update
    suspend fun updateTrustedContact(contact: TrustedContactEntity)

    @Query("DELETE FROM trusted_contacts WHERE id = :id")
    suspend fun deleteTrustedContact(id: Int)

    // Unlocked Affirmation Cards
    @Query("SELECT * FROM unlocked_cards ORDER BY unlockedAt DESC")
    fun observeUnlockedCards(): Flow<List<UnlockedCardEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUnlockedCard(card: UnlockedCardEntity)

    // Garden of Trust Seeds
    @Query("SELECT * FROM garden_seeds ORDER BY strengthId ASC")
    fun observeGardenSeeds(): Flow<List<GardenSeedEntity>>

    @Query("SELECT COUNT(*) FROM garden_seeds")
    suspend fun countGardenSeeds(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertGardenSeeds(seeds: List<GardenSeedEntity>)

    @Query("UPDATE garden_seeds SET isPlanted = 1, plantedAt = :timestamp WHERE strengthId = :strengthId")
    suspend fun plantSeed(strengthId: String, timestamp: Long = System.currentTimeMillis())

    @Query("UPDATE garden_seeds SET waterCount = waterCount + 1 WHERE strengthId = :strengthId")
    suspend fun waterSeed(strengthId: String)

    // Emotional Check-Ins
    @Query("SELECT * FROM emotional_checkins ORDER BY createdAt DESC LIMIT 25")
    fun observeRecentCheckIns(): Flow<List<EmotionalCheckInEntity>>

    @Insert
    suspend fun insertCheckIn(checkIn: EmotionalCheckInEntity)
}
