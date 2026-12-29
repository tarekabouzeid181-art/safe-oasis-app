package com.example.data

import com.example.data.local.EmotionalCheckInEntity
import com.example.data.local.GardenSeedEntity
import com.example.data.local.OasisDao
import com.example.data.local.OasisPreferences
import com.example.data.local.OasisUserPrefs
import com.example.data.local.TrustedContactEntity
import com.example.data.local.UnlockedCardEntity
import com.example.data.model.ALL_AFFIRMATION_CARDS
import com.example.data.model.AgeMode
import com.example.data.model.CalmingTrack
import com.example.data.model.STARTER_GARDEN_SEEDS
import kotlinx.coroutines.flow.Flow

class OasisRepository(
    private val dao: OasisDao,
    private val preferences: OasisPreferences
) {
    val userPrefs: Flow<OasisUserPrefs> = preferences.prefsFlow
    val trustedContacts: Flow<List<TrustedContactEntity>> = dao.observeTrustedContacts()
    val unlockedCards: Flow<List<UnlockedCardEntity>> = dao.observeUnlockedCards()
    val gardenSeeds: Flow<List<GardenSeedEntity>> = dao.observeGardenSeeds()
    val recentCheckIns: Flow<List<EmotionalCheckInEntity>> = dao.observeRecentCheckIns()

    suspend fun ensureStarterGardenSeeded() {
        if (dao.countGardenSeeds() == 0) {
            val starter = STARTER_GARDEN_SEEDS.mapIndexed { index, (id, pair) ->
                GardenSeedEntity(
                    strengthId = id,
                    strengthName = pair.first,
                    description = pair.second,
                    waterCount = if (index == 0) 1 else 0,
                    isPlanted = index == 0
                )
            }
            dao.insertGardenSeeds(starter)
        }
    }

    suspend fun setAgeMode(mode: AgeMode) = preferences.setAgeMode(mode)
    suspend fun setParentPin(pin: String) = preferences.setParentPin(pin)
    suspend fun setScreenTimeLimit(minutes: Int) = preferences.setScreenTimeLimit(minutes)
    suspend fun setFavoriteAudioTrack(track: CalmingTrack) = preferences.setFavoriteAudioTrack(track)
    suspend fun completeOnboarding() = preferences.setOnboardingComplete(true)

    suspend fun addTrustedContact(name: String, relationship: String, phone: String, colorHex: Long) {
        dao.insertTrustedContact(
            TrustedContactEntity(
                name = name.trim(),
                relationship = relationship.trim(),
                phoneNumber = phone.trim(),
                colorTagHex = colorHex
            )
        )
    }

    suspend fun deleteTrustedContact(id: Int) = dao.deleteTrustedContact(id)

    suspend fun unlockCard(cardId: String) {
        val template = ALL_AFFIRMATION_CARDS.find { it.id == cardId } ?: return
        dao.insertUnlockedCard(
            UnlockedCardEntity(
                cardId = template.id,
                category = template.category.label,
                title = template.title,
                message = template.message,
                sourceLabel = template.sourceLabel
            )
        )
    }

    suspend fun plantSeed(strengthId: String) = dao.plantSeed(strengthId)

    suspend fun logCheckInAndWaterSeed(
        islandId: String,
        feelingLabel: String,
        bodyZone: String,
        note: String,
        strengthIdToWater: String?
    ) {
        dao.insertCheckIn(
            EmotionalCheckInEntity(
                islandId = islandId,
                feelingLabel = feelingLabel,
                bodyZone = bodyZone,
                note = note.trim()
            )
        )
        if (!strengthIdToWater.isNullOrBlank()) {
            dao.plantSeed(strengthIdToWater)
            dao.waterSeed(strengthIdToWater)
        }
    }
}
