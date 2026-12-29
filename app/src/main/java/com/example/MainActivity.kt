package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.model.EmotionIsland
import com.example.ui.screens.AffirmationAlbumScreen
import com.example.ui.screens.BreathingHubScreen
import com.example.ui.screens.CityOfKindnessScreen
import com.example.ui.screens.EmotionIslandScreen
import com.example.ui.screens.GardenOfTrustScreen
import com.example.ui.screens.HomeOasisScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.ParentHubScreen
import com.example.ui.screens.SleepJourneyScreen
import com.example.ui.theme.SafeOasisTheme
import com.example.viewmodel.SafeOasisViewModel

object OasisRoutes {
    const val ONBOARDING = "onboarding"
    const val HOME = "home"
    const val ISLAND = "island/{islandId}"
    const val BREATHING = "breathing"
    const val GARDEN = "garden"
    const val KINDNESS = "kindness"
    const val SLEEP = "sleep"
    const val ALBUM = "album"
    const val PARENT_HUB = "parent_hub"

    fun islandRoute(island: EmotionIsland) = "island/${island.id}"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SafeOasisTheme {
                SafeOasisApp()
            }
        }
    }
}

@Composable
fun SafeOasisApp(
    viewModel: SafeOasisViewModel = viewModel()
) {
    val navController = rememberNavController()
    val prefs by viewModel.userPrefs.collectAsStateWithLifecycle()
    val trustedContacts by viewModel.trustedContacts.collectAsStateWithLifecycle()
    val unlockedCards by viewModel.unlockedCards.collectAsStateWithLifecycle()
    val gardenSeeds by viewModel.gardenSeeds.collectAsStateWithLifecycle()
    val recentCheckIns by viewModel.recentCheckIns.collectAsStateWithLifecycle()
    val focusedIsland by viewModel.focusedIsland.collectAsStateWithLifecycle()
    val sessionMinutes by viewModel.sessionMinutesElapsed.collectAsStateWithLifecycle()
    val showBreakBanner by viewModel.showScreenTimeBreakBanner.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.ttsSpeaker.isSpeaking.collectAsStateWithLifecycle()
    val isAudioPlaying by viewModel.audioEngine.isPlaying.collectAsStateWithLifecycle()
    val activeAudioTrack by viewModel.audioEngine.activeTrack.collectAsStateWithLifecycle()

    LaunchedEffect(prefs.hasSeenOnboarding) {
        if (prefs.hasSeenOnboarding && navController.currentDestination?.route == OasisRoutes.ONBOARDING) {
            navController.navigate(OasisRoutes.HOME) {
                popUpTo(OasisRoutes.ONBOARDING) { inclusive = true }
            }
        }
    }

    val startDest = if (prefs.hasSeenOnboarding) OasisRoutes.HOME else OasisRoutes.ONBOARDING

    NavHost(
        navController = navController,
        startDestination = startDest,
        enterTransition = {
            fadeIn(animationSpec = tween(280)) + scaleIn(
                initialScale = 0.94f,
                animationSpec = tween(280)
            )
        },
        exitTransition = { fadeOut(animationSpec = tween(220)) },
        popEnterTransition = {
            fadeIn(animationSpec = tween(250)) + scaleIn(
                initialScale = 0.96f,
                animationSpec = tween(250)
            )
        },
        popExitTransition = { fadeOut(animationSpec = tween(220)) }
    ) {
        composable(OasisRoutes.ONBOARDING) {
            OnboardingScreen(
                initialAgeMode = prefs.ageMode,
                isSpeaking = isSpeaking,
                onToggleSpeak = { viewModel.ttsSpeaker.toggleSpeak(it) },
                onContinue = { mode ->
                    viewModel.completeOnboarding(mode)
                    navController.navigate(OasisRoutes.HOME) {
                        popUpTo(OasisRoutes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }

        composable(OasisRoutes.HOME) {
            HomeOasisScreen(
                ageMode = prefs.ageMode,
                focusedIsland = focusedIsland,
                unlockedCardCount = unlockedCards.size,
                showBreakBanner = showBreakBanner,
                isSpeaking = isSpeaking,
                onToggleSpeak = { viewModel.ttsSpeaker.toggleSpeak(it) },
                onSelectAgeMode = { viewModel.setAgeMode(it) },
                onOpenIsland = { island ->
                    viewModel.ttsSpeaker.stop()
                    navController.navigate(OasisRoutes.islandRoute(island))
                },
                onHoverFocusIsland = { viewModel.setFocusedIsland(it) },
                onPlaySensoryChime = { freq -> viewModel.audioEngine.playGentleChime(freq) },
                onOpenBreathingStudio = {
                    viewModel.ttsSpeaker.stop()
                    navController.navigate(OasisRoutes.BREATHING)
                },
                onOpenGarden = {
                    viewModel.ttsSpeaker.stop()
                    navController.navigate(OasisRoutes.GARDEN)
                },
                onOpenCityOfKindness = {
                    viewModel.ttsSpeaker.stop()
                    navController.navigate(OasisRoutes.KINDNESS)
                },
                onOpenSleepJourney = {
                    viewModel.ttsSpeaker.stop()
                    navController.navigate(OasisRoutes.SLEEP)
                },
                onOpenAlbum = {
                    viewModel.ttsSpeaker.stop()
                    navController.navigate(OasisRoutes.ALBUM)
                },
                onOpenParentHub = {
                    viewModel.ttsSpeaker.stop()
                    navController.navigate(OasisRoutes.PARENT_HUB)
                },
                onDismissBreakBanner = { viewModel.dismissBreakBanner() }
            )
        }

        composable(
            route = OasisRoutes.ISLAND,
            arguments = listOf(navArgument("islandId") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("islandId")
            val island = EmotionIsland.entries.find { it.id == id } ?: EmotionIsland.DEPRESSION
            EmotionIslandScreen(
                island = island,
                ageMode = prefs.ageMode,
                trustedContacts = trustedContacts,
                favoriteTrack = prefs.favoriteAudioTrack,
                isAudioPlaying = isAudioPlaying,
                activeAudioTrack = activeAudioTrack,
                isSpeaking = isSpeaking,
                onToggleSpeak = { viewModel.ttsSpeaker.toggleSpeak(it) },
                onToggleAudio = { viewModel.audioEngine.toggle(it) },
                onSelectFavoriteTrack = { viewModel.setFavoriteAudioTrack(it) },
                onPlayChime = { freq -> viewModel.audioEngine.playGentleChime(freq) },
                onOpenParentHub = { navController.navigate(OasisRoutes.PARENT_HUB) },
                onCompleteIsland = { zones, cardId ->
                    viewModel.unlockCard(cardId)
                    val zoneNames = zones.joinToString(", ") { it.label }.ifBlank { "General check-in" }
                    viewModel.logCheckInAndWaterSeed(
                        islandId = island.id,
                        feelingLabel = island.shortTitle,
                        bodyZone = zoneNames,
                        note = "Explored ${island.title}",
                        strengthIdToWater = "bravery"
                    )
                },
                onBack = {
                    viewModel.ttsSpeaker.stop()
                    viewModel.audioEngine.stop()
                    navController.popBackStack()
                }
            )
        }

        composable(OasisRoutes.BREATHING) {
            BreathingHubScreen(
                isSpeaking = isSpeaking,
                onToggleSpeak = { viewModel.ttsSpeaker.toggleSpeak(it) },
                onUnlockCalmWaveCard = { viewModel.unlockCard("card_calm_wave") },
                onBack = {
                    viewModel.ttsSpeaker.stop()
                    navController.popBackStack()
                }
            )
        }

        composable(OasisRoutes.GARDEN) {
            GardenOfTrustScreen(
                seeds = gardenSeeds,
                recentCheckIns = recentCheckIns,
                isSpeaking = isSpeaking,
                onToggleSpeak = { viewModel.ttsSpeaker.toggleSpeak(it) },
                onPlantSeed = { viewModel.plantSeed(it) },
                onWaterWithCheckIn = { strengthId, feeling, note ->
                    viewModel.logCheckInAndWaterSeed(
                        islandId = "garden",
                        feelingLabel = feeling,
                        bodyZone = "Heart check-in",
                        note = note,
                        strengthIdToWater = strengthId
                    )
                },
                onPlayChime = { freq -> viewModel.audioEngine.playGentleChime(freq) },
                onBack = {
                    viewModel.ttsSpeaker.stop()
                    navController.popBackStack()
                }
            )
        }

        composable(OasisRoutes.KINDNESS) {
            CityOfKindnessScreen(
                isSpeaking = isSpeaking,
                onToggleSpeak = { viewModel.ttsSpeaker.toggleSpeak(it) },
                onUnlockKindnessCard = { viewModel.unlockCard("card_focus_kindness") },
                onBack = {
                    viewModel.ttsSpeaker.stop()
                    navController.popBackStack()
                }
            )
        }

        composable(OasisRoutes.SLEEP) {
            SleepJourneyScreen(
                favoriteTrack = prefs.favoriteAudioTrack,
                isAudioPlaying = isAudioPlaying,
                isSpeaking = isSpeaking,
                onToggleSpeak = { viewModel.ttsSpeaker.toggleSpeak(it) },
                onToggleAudio = { viewModel.audioEngine.toggle(it) },
                onBack = {
                    viewModel.ttsSpeaker.stop()
                    viewModel.audioEngine.stop()
                    navController.popBackStack()
                }
            )
        }

        composable(OasisRoutes.ALBUM) {
            AffirmationAlbumScreen(
                unlockedCards = unlockedCards,
                isSpeaking = isSpeaking,
                onToggleSpeak = { viewModel.ttsSpeaker.toggleSpeak(it) },
                onBack = {
                    viewModel.ttsSpeaker.stop()
                    navController.popBackStack()
                }
            )
        }

        composable(OasisRoutes.PARENT_HUB) {
            ParentHubScreen(
                prefs = prefs,
                trustedContacts = trustedContacts,
                sessionMinutesElapsed = sessionMinutes,
                isSpeaking = isSpeaking,
                onToggleSpeak = { viewModel.ttsSpeaker.toggleSpeak(it) },
                onSetAgeMode = { viewModel.setAgeMode(it) },
                onSetScreenTimeLimit = { viewModel.setScreenTimeLimit(it) },
                onSetFavoriteAudioTrack = { viewModel.setFavoriteAudioTrack(it) },
                onSetParentPin = { viewModel.setParentPin(it) },
                onAddTrustedContact = { name, role, phone, colorHex ->
                    viewModel.addTrustedContact(name, role, phone, colorHex)
                },
                onDeleteTrustedContact = { viewModel.deleteTrustedContact(it) },
                onBack = {
                    viewModel.ttsSpeaker.stop()
                    navController.popBackStack()
                }
            )
        }
    }
}
