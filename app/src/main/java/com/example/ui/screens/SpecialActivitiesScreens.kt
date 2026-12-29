package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.EmotionalCheckInEntity
import com.example.data.local.GardenSeedEntity
import com.example.data.model.CalmingTrack
import com.example.data.model.KINDNESS_SCENARIOS
import com.example.data.model.KindnessOption
import com.example.data.model.SLEEP_JOURNEY_CHAPTERS
import com.example.ui.components.OasisTopBar
import com.example.ui.theme.MossInk
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SageSoft
import com.example.ui.theme.SafetyAccent
import com.example.ui.theme.SleepDeepSky
import com.example.ui.theme.SleepMoonGold
import com.example.ui.theme.SleepSoftIndigo
import com.example.ui.theme.SoftStone
import com.example.ui.theme.WarmCream

@Composable
fun CityOfKindnessScreen(
    isSpeaking: Boolean,
    onToggleSpeak: (String) -> Unit,
    onUnlockKindnessCard: () -> Unit,
    onBack: () -> Unit
) {
    var scenarioIdx by remember { mutableIntStateOf(0) }
    var chosenOption by remember { mutableStateOf<KindnessOption?>(null) }
    val scenario = KINDNESS_SCENARIOS[scenarioIdx % KINDNESS_SCENARIOS.size]

    val readText = "${scenario.title}. ${scenario.sceneText}" +
        (chosenOption?.let { " ${it.response} ${it.caregiverPrompt}" } ?: "")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFF5ECE3), Color(0xFFEBE2D8))))
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OasisTopBar(
                title = "City of Kindness",
                onBack = onBack,
                textToRead = readText,
                isSpeaking = isSpeaking,
                onToggleSpeak = onToggleSpeak,
                accentColor = SafetyAccent
            )

            Image(
                painter = painterResource(id = R.drawable.img_kindness_city),
                contentDescription = "Watercolor storybook illustration of the City of Kindness",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .clip(RoundedCornerShape(26.dp))
            )

            Surface(
                shape = RoundedCornerShape(26.dp),
                color = WarmCream,
                tonalElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Parent & Child Co-Play · Story ${scenarioIdx + 1} of ${KINDNESS_SCENARIOS.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = SafetyAccent
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = scenario.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MossInk
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = scenario.sceneText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MossInk
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    scenario.options.forEachIndexed { idx, opt ->
                        val selected = chosenOption == opt
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = if (selected) SafetyAccent.copy(alpha = 0.18f) else Color(0xFFF3EFE6),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable {
                                    chosenOption = opt
                                    onUnlockKindnessCard()
                                }
                                .testTag("kindness_option_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Favorite,
                                    contentDescription = "Kind choice",
                                    tint = SafetyAccent,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = opt.text,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MossInk
                                )
                            }
                        }
                    }

                    AnimatedVisibility(visible = chosenOption != null) {
                        chosenOption?.let { opt ->
                            Column(modifier = Modifier.padding(top = 12.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = Color(0xFFEAF3E8),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = opt.response,
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MossInk
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = opt.caregiverPrompt,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = SageDeep
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Button(
                                    onClick = {
                                        scenarioIdx = (scenarioIdx + 1) % KINDNESS_SCENARIOS.size
                                        chosenOption = null
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = SafetyAccent),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .minimumInteractiveComponentSize()
                                        .testTag("next_kindness_story_button")
                                ) {
                                    Text("Next Story")
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun GardenOfTrustScreen(
    seeds: List<GardenSeedEntity>,
    recentCheckIns: List<EmotionalCheckInEntity>,
    isSpeaking: Boolean,
    onToggleSpeak: (String) -> Unit,
    onPlantSeed: (String) -> Unit,
    onWaterWithCheckIn: (strengthId: String, feeling: String, note: String) -> Unit,
    onPlayChime: (Double) -> Unit,
    onBack: () -> Unit
) {
    var selectedStrengthId by remember { mutableStateOf("patience") }
    var checkInFeeling by remember { mutableStateOf("Calm") }
    var checkInNote by remember { mutableStateOf("") }
    var wateredFeedback by remember { mutableStateOf<String?>(null) }

    val speech = "Welcome to the Garden of Trust. Plant seeds for Patience, Kindness, Creativity, Bravery, and Curiosity. " +
        "Water them by sharing a small real-world check-in about how your heart feels today."

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(SageSoft, SagePrimary)))
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OasisTopBar(
                title = "Garden of Trust",
                onBack = onBack,
                textToRead = speech,
                isSpeaking = isSpeaking,
                onToggleSpeak = onToggleSpeak,
                accentColor = SageDeep
            )

            Image(
                painter = painterResource(id = R.drawable.img_garden_meadow),
                contentDescription = "Sunlit pastel meadow for the Garden of Trust",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(165.dp)
                    .clip(RoundedCornerShape(26.dp))
            )

            // Virtual Strength Seeds Row
            Surface(
                shape = RoundedCornerShape(26.dp),
                color = WarmCream,
                tonalElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Your Strength Seeds",
                        style = MaterialTheme.typography.titleLarge,
                        color = MossInk
                    )
                    Text(
                        text = "Tap any seed to select it for planting or watering:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftStone
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    seeds.forEach { seed ->
                        val selected = selectedStrengthId == seed.strengthId
                        val stageLabel = when {
                            !seed.isPlanted -> "Unplanted Seed"
                            seed.waterCount >= 4 -> "Full Blossom (${seed.waterCount} waters)"
                            seed.waterCount >= 2 -> "Leafy Sprout (${seed.waterCount} waters)"
                            else -> "Tiny Shoot (${seed.waterCount} water)"
                        }
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = if (selected) SagePrimary.copy(alpha = 0.22f) else Color(0xFFF3EFE6),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { selectedStrengthId = seed.strengthId }
                                .testTag("garden_seed_${seed.strengthId}")
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                SeedGrowthIcon(waterCount = if (seed.isPlanted) seed.waterCount else 0)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = seed.strengthName,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MossInk
                                    )
                                    Text(
                                        text = "$stageLabel · ${seed.description}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SoftStone
                                    )
                                }
                                if (!seed.isPlanted) {
                                    FilledTonalButton(
                                        onClick = {
                                            onPlantSeed(seed.strengthId)
                                            onPlayChime(523.25)
                                        },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    ) {
                                        Text("Plant")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Real-world emotional check-in to water chosen seed
            Surface(
                shape = RoundedCornerShape(26.dp),
                color = WarmCream,
                tonalElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Water With an Emotional Check-In",
                        style = MaterialTheme.typography.titleLarge,
                        color = MossInk
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("Calm", "Sad", "Worried", "Brave").forEach { feeling ->
                            val active = checkInFeeling == feeling
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = if (active) SageDeep else Color(0xFFEBE7DC),
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(50))
                                    .clickable { checkInFeeling = feeling }
                                    .testTag("checkin_feeling_${feeling.lowercase()}")
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(vertical = 10.dp)
                                ) {
                                    Text(
                                        text = feeling,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (active) Color.White else MossInk
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = checkInNote,
                        onValueChange = { checkInNote = it },
                        label = { Text("Small thought or kind thing you did today (optional)") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("garden_checkin_note_input")
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            onWaterWithCheckIn(selectedStrengthId, checkInFeeling, checkInNote)
                            onPlayChime(659.25)
                            wateredFeedback = "Watered $selectedStrengthId with your '$checkInFeeling' check-in!"
                            checkInNote = ""
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SageDeep),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("water_seed_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WaterDrop,
                            contentDescription = "Water seed",
                            tint = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Log Check-In & Water Seed")
                    }

                    wateredFeedback?.let {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = SageDeep
                        )
                    }
                }
            }

            if (recentCheckIns.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = WarmCream.copy(alpha = 0.92f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Recent Check-Ins (Stored Locally)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MossInk
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        recentCheckIns.take(4).forEach { entry ->
                            Text(
                                text = "• ${entry.feelingLabel}" + if (entry.note.isNotBlank()) " — ${entry.note}" else "",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SoftStone,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SeedGrowthIcon(waterCount: Int) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(Color(0xFFE4EFE2))
    ) {
        Canvas(modifier = Modifier.size(30.dp)) {
            val w = size.width
            val h = size.height
            drawCircle(
                color = Color(0xFF9C7A54),
                radius = w * 0.22f,
                center = Offset(w * 0.5f, h * 0.78f)
            )
            if (waterCount >= 1) {
                drawLine(
                    color = SageDeep,
                    start = Offset(w * 0.5f, h * 0.75f),
                    end = Offset(w * 0.5f, h * 0.35f),
                    strokeWidth = 4f
                )
            }
            if (waterCount >= 2) {
                drawCircle(
                    color = SagePrimary,
                    radius = w * 0.16f,
                    center = Offset(w * 0.36f, h * 0.48f)
                )
                drawCircle(
                    color = SagePrimary,
                    radius = w * 0.16f,
                    center = Offset(w * 0.64f, h * 0.44f)
                )
            }
            if (waterCount >= 4) {
                drawCircle(
                    color = Color(0xFFF3B4A2),
                    radius = w * 0.18f,
                    center = Offset(w * 0.5f, h * 0.26f)
                )
            }
        }
        if (waterCount == 0) {
            Icon(
                imageVector = Icons.Rounded.LocalFlorist,
                contentDescription = "Seed",
                tint = SoftStone.copy(alpha = 0.6f),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun SleepJourneyScreen(
    favoriteTrack: CalmingTrack,
    isAudioPlaying: Boolean,
    isSpeaking: Boolean,
    onToggleSpeak: (String) -> Unit,
    onToggleAudio: (CalmingTrack) -> Unit,
    onBack: () -> Unit
) {
    var chapterIndex by remember { mutableIntStateOf(0) }
    val chapter = SLEEP_JOURNEY_CHAPTERS[chapterIndex]
    val dimAlpha by animateFloatAsState(
        targetValue = chapter.dimLevel,
        animationSpec = tween(900),
        label = "sleep_dim"
    )
    val bgTop by animateColorAsState(
        targetValue = Color(0xFF566082).copy(alpha = 1f),
        label = "sleep_top"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(bgTop, SleepSoftIndigo, SleepDeepSky)))
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        // Progressive visual dimming veil for gentle bedtime wind-down
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF090D1A).copy(alpha = dimAlpha * 0.72f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OasisTopBar(
                title = "Peaceful Sleep Journey",
                onBack = onBack,
                textToRead = "${chapter.title}. ${chapter.storyText}",
                isSpeaking = isSpeaking,
                onToggleSpeak = onToggleSpeak,
                accentColor = SleepSoftIndigo
            )

            Image(
                painter = painterResource(id = R.drawable.img_sleep_sky),
                contentDescription = "Dreamy twilight sky with crescent moon and fireflies",
                contentScale = ContentScale.Crop,
                alpha = 1f - dimAlpha * 0.35f,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .clip(RoundedCornerShape(26.dp))
            )

            Surface(
                shape = RoundedCornerShape(26.dp),
                color = WarmCream.copy(alpha = (0.94f - dimAlpha * 0.20f).coerceAtLeast(0.75f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Bedtime,
                            contentDescription = "Bedtime chapter",
                            tint = SleepSoftIndigo
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = chapter.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = MossInk
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = chapter.storyText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MossInk
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        FilledTonalButton(
                            onClick = { onToggleAudio(favoriteTrack) },
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("sleep_audio_toggle")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MusicNote,
                                contentDescription = "Night sound",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isAudioPlaying) "Pause Night Sound" else "Play ${favoriteTrack.title}")
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (chapterIndex > 0) {
                            FilledTonalButton(
                                onClick = { chapterIndex -= 1 },
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                            ) {
                                Text("Previous")
                            }
                        }
                        Button(
                            onClick = {
                                if (chapterIndex < SLEEP_JOURNEY_CHAPTERS.lastIndex) {
                                    chapterIndex += 1
                                    val next = SLEEP_JOURNEY_CHAPTERS[chapterIndex]
                                    onToggleSpeak("${next.title}. ${next.storyText}")
                                } else {
                                    chapterIndex = 0
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SleepSoftIndigo),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .weight(1.4f)
                                .minimumInteractiveComponentSize()
                                .testTag("next_sleep_chapter_button")
                        ) {
                            Text(
                                text = if (chapterIndex < SLEEP_JOURNEY_CHAPTERS.lastIndex) {
                                    "Dim & Next Part"
                                } else {
                                    "Restart Story"
                                },
                                color = SleepMoonGold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
