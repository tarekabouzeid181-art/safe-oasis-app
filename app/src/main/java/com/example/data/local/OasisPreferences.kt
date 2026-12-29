package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AgeMode
import com.example.data.model.CalmingTrack
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.oasisDataStore: DataStore<Preferences> by preferencesDataStore(name = "safe_oasis_prefs")

data class OasisUserPrefs(
    val ageMode: AgeMode = AgeMode.OLDER_NAVIGATORS_8_12,
    val parentPin: String = "1234",
    val screenTimeLimitMinutes: Int = 20,
    val favoriteAudioTrack: CalmingTrack = CalmingTrack.OCEAN_WAVES,
    val hasSeenOnboarding: Boolean = false
)

class OasisPreferences(private val context: Context) {
    private object Keys {
        val AGE_MODE = stringPreferencesKey("age_mode")
        val PARENT_PIN = stringPreferencesKey("parent_pin")
        val SCREEN_TIME_LIMIT = intPreferencesKey("screen_time_limit")
        val FAVORITE_AUDIO_TRACK = stringPreferencesKey("favorite_audio_track")
        val HAS_SEEN_ONBOARDING = booleanPreferencesKey("has_seen_onboarding")
    }

    val prefsFlow: Flow<OasisUserPrefs> = context.oasisDataStore.data.map { prefs ->
        val ageModeName = prefs[Keys.AGE_MODE]
        val ageMode = AgeMode.entries.find { it.name == ageModeName } ?: AgeMode.OLDER_NAVIGATORS_8_12
        val trackId = prefs[Keys.FAVORITE_AUDIO_TRACK]
        val track = CalmingTrack.entries.find { it.id == trackId } ?: CalmingTrack.OCEAN_WAVES
        OasisUserPrefs(
            ageMode = ageMode,
            parentPin = prefs[Keys.PARENT_PIN] ?: "1234",
            screenTimeLimitMinutes = prefs[Keys.SCREEN_TIME_LIMIT] ?: 20,
            favoriteAudioTrack = track,
            hasSeenOnboarding = prefs[Keys.HAS_SEEN_ONBOARDING] ?: false
        )
    }

    suspend fun setAgeMode(mode: AgeMode) {
        context.oasisDataStore.edit { it[Keys.AGE_MODE] = mode.name }
    }

    suspend fun setParentPin(pin: String) {
        context.oasisDataStore.edit { it[Keys.PARENT_PIN] = pin }
    }

    suspend fun setScreenTimeLimit(minutes: Int) {
        context.oasisDataStore.edit { it[Keys.SCREEN_TIME_LIMIT] = minutes }
    }

    suspend fun setFavoriteAudioTrack(track: CalmingTrack) {
        context.oasisDataStore.edit { it[Keys.FAVORITE_AUDIO_TRACK] = track.id }
    }

    suspend fun setOnboardingComplete(complete: Boolean = true) {
        context.oasisDataStore.edit { it[Keys.HAS_SEEN_ONBOARDING] = complete }
    }
}
