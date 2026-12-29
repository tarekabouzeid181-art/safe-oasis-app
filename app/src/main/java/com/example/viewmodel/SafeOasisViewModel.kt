package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.CalmingAudioEngine
import com.example.audio.TtsSpeaker
import com.example.data.OasisRepository
import com.example.data.local.EmotionalCheckInEntity
import com.example.data.local.GardenSeedEntity
import com.example.data.local.OasisPreferences
import com.example.data.local.OasisUserPrefs
import com.example.data.local.SafeOasisDatabase
import com.example.data.local.TrustedContactEntity
import com.example.data.local.UnlockedCardEntity
import com.example.data.model.AgeMode
import com.example.data.model.CalmingTrack
import com.example.data.model.EmotionIsland
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SafeOasisViewModel(application: Application) : AndroidViewModel(application) {
    private val db = SafeOasisDatabase.getInstance(application)
    private val prefs = OasisPreferences(application)
    private val repository = OasisRepository(db.oasisDao(), prefs)

    val ttsSpeaker = TtsSpeaker(application)
    val audioEngine = CalmingAudioEngine()

    val userPrefs: StateFlow<OasisUserPrefs> = repository.userPrefs.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = OasisUserPrefs()
    )

    val trustedContacts: StateFlow<List<TrustedContactEntity>> = repository.trustedContacts.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val unlockedCards: StateFlow<List<UnlockedCardEntity>> = repository.unlockedCards.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val gardenSeeds: StateFlow<List<GardenSeedEntity>> = repository.gardenSeeds.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val recentCheckIns: StateFlow<List<EmotionalCheckInEntity>> = repository.recentCheckIns.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _focusedIsland = MutableStateFlow<EmotionIsland?>(null)
    val focusedIsland: StateFlow<EmotionIsland?> = _focusedIsland.asStateFlow()

    private val _sessionMinutesElapsed = MutableStateFlow(0)
    val sessionMinutesElapsed: StateFlow<Int> = _sessionMinutesElapsed.asStateFlow()

    private val _showScreenTimeBreakBanner = MutableStateFlow(false)
    val showScreenTimeBreakBanner: StateFlow<Boolean> = _showScreenTimeBreakBanner.asStateFlow()

    private var breakReminderDismissedThisSession = false

    init {
        viewModelScope.launch {
            repository.ensureStarterGardenSeeded()
        }
        viewModelScope.launch {
            while (true) {
                delay(60_000L)
                _sessionMinutesElapsed.value += 1
                val limit = userPrefs.value.screenTimeLimitMinutes
                if (limit > 0 && _sessionMinutesElapsed.value >= limit && !breakReminderDismissedThisSession) {
                    _showScreenTimeBreakBanner.value = true
                }
            }
        }
    }

    fun setFocusedIsland(island: EmotionIsland?) {
        _focusedIsland.value = island
    }

    fun dismissBreakBanner() {
        breakReminderDismissedThisSession = true
        _showScreenTimeBreakBanner.value = false
    }

    fun setAgeMode(mode: AgeMode) {
        viewModelScope.launch { repository.setAgeMode(mode) }
    }

    fun completeOnboarding(selectedMode: AgeMode) {
        viewModelScope.launch {
            repository.setAgeMode(selectedMode)
            repository.completeOnboarding()
        }
    }

    fun setParentPin(pin: String) {
        viewModelScope.launch { repository.setParentPin(pin) }
    }

    fun setScreenTimeLimit(minutes: Int) {
        viewModelScope.launch {
            repository.setScreenTimeLimit(minutes)
            breakReminderDismissedThisSession = false
            _showScreenTimeBreakBanner.value = false
        }
    }

    fun setFavoriteAudioTrack(track: CalmingTrack) {
        viewModelScope.launch { repository.setFavoriteAudioTrack(track) }
    }

    fun addTrustedContact(name: String, relationship: String, phone: String, colorHex: Long) {
        if (name.isBlank() || phone.isBlank()) return
        viewModelScope.launch {
            repository.addTrustedContact(name, relationship, phone, colorHex)
        }
    }

    fun deleteTrustedContact(id: Int) {
        viewModelScope.launch { repository.deleteTrustedContact(id) }
    }

    fun unlockCard(cardId: String) {
        viewModelScope.launch { repository.unlockCard(cardId) }
    }

    fun plantSeed(strengthId: String) {
        viewModelScope.launch { repository.plantSeed(strengthId) }
    }

    fun logCheckInAndWaterSeed(
        islandId: String,
        feelingLabel: String,
        bodyZone: String,
        note: String,
        strengthIdToWater: String?
    ) {
        viewModelScope.launch {
            repository.logCheckInAndWaterSeed(
                islandId = islandId,
                feelingLabel = feelingLabel,
                bodyZone = bodyZone,
                note = note,
                strengthIdToWater = strengthIdToWater
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        ttsSpeaker.shutdown()
        audioEngine.release()
    }
}
