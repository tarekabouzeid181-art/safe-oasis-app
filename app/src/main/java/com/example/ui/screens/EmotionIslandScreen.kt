package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.TrustedContactEntity
import com.example.data.model.ALL_AFFIRMATION_CARDS
import com.example.data.model.AgeMode
import com.example.data.model.BodyZone
import com.example.data.model.COGNITIVE_REFRAMING_CARDS
import com.example.data.model.CalmingTrack
import com.example.data.model.EmotionIsland
import com.example.data.model.ReframingCard
import com.example.ui.components.CompanionCreature
import com.example.ui.components.InteractiveBodyMap
import com.example.ui.components.OasisTopBar
import com.example.ui.theme.MossInk
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SoftStone
import com.example.ui.theme.WarmCream

@Composable
fun EmotionIslandScreen(
    island: EmotionIsland,
    ageMode: AgeMode,
    trustedContacts: List<TrustedContactEntity>,
    favoriteTrack: CalmingTrack,
    isAudioPlaying: Boolean,
    activeAudioTrack: CalmingTrack,
    isSpeaking: Boolean,
    onToggleSpeak: (String) -> Unit,
    onToggleAudio: (CalmingTrack) -> Unit,
    onSelectFavoriteTrack: (CalmingTrack) -> Unit,
    onPlayChime: (Double) -> Unit,
    onOpenParentHub: () -> Unit,
    onCompleteIsland: (selectedZones: Set<BodyZone>, cardId: String) -> Unit,
    onBack: () -> Unit
) {
    var currentStep by remember { mutableIntStateOf(0) } // 0=Body Check, 1=Naming, 2=Action
    var selectedZones by remember { mutableStateOf(setOf<BodyZone>()) }
    var cardUnlockedDialog by remember { mutableStateOf(false) }

    val bgColor by animateColorAsState(island.bgColor, tween(450), label = "island_bg")
    val stepTitles = listOf("1. Body Check", "2. Naming", "3. Action")

    val currentSpeech = when (currentStep) {
        0 -> "Step 1: Body Check on ${island.title}. Where do you notice this feeling in your body? Tap any spot on the body map."
        1 -> {
            val story = if (ageMode == AgeMode.EARLY_EXPLORERS_4_7) {
                island.earlyExplorerStory
            } else {
                island.olderNavigatorStory
            }
            "Step 2: Naming the feeling. $story ${island.validationText}"
        }
        else -> "Step 3: Gentle Action on ${island.title}. Try this calming tool at your own pace."
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter)
        ) {
            OasisTopBar(
                title = island.title,
                onBack = onBack,
                textToRead = currentSpeech,
                isSpeaking = isSpeaking,
                onToggleSpeak = onToggleSpeak,
                accentColor = island.accentColor
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 3-Step Guided Flow Progress Pills
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                stepTitles.forEachIndexed { idx, label ->
                    val active = currentStep == idx
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (active) island.accentColor else WarmCream.copy(alpha = 0.85f),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50))
                            .clickable { currentStep = idx }
                            .testTag("island_step_$idx")
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp)
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (active) Color.White else MossInk
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            AnimatedContent(targetState = currentStep, label = "island_step_content") { step ->
                when (step) {
                    0 -> {
                        Surface(
                            shape = RoundedCornerShape(26.dp),
                            color = WarmCream,
                            tonalElevation = 2.dp,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(18.dp)) {
                                Text(
                                    text = "How do I feel it in my body?",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MossInk
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Tap where you notice heaviness, butterflies, tightness, or coldness. Every clue helps!",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SoftStone
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                InteractiveBodyMap(
                                    selectedZones = selectedZones,
                                    accentColor = island.accentColor,
                                    onToggleZone = { zone ->
                                        selectedZones = if (selectedZones.contains(zone)) {
                                            selectedZones - zone
                                        } else {
                                            selectedZones + zone
                                        }
                                        onPlayChime(440.0)
                                    }
                                )
                            }
                        }
                    }

                    1 -> {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Surface(
                                shape = RoundedCornerShape(26.dp),
                                color = WarmCream,
                                tonalElevation = 2.dp,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(18.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    CompanionCreature(
                                        selectedIsland = island,
                                        size = 108.dp,
                                        showMoodPill = false
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = "What do I call this feeling?",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = MossInk
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = if (ageMode == AgeMode.EARLY_EXPLORERS_4_7) {
                                            island.earlyExplorerStory
                                        } else {
                                            island.olderNavigatorStory
                                        },
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MossInk
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Surface(
                                        shape = RoundedCornerShape(18.dp),
                                        color = island.bgColor.copy(alpha = 0.7f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = island.validationText,
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MossInk,
                                            modifier = Modifier.padding(14.dp)
                                        )
                                    }
                                }
                            }

                            // Cognitive Reframing Cards (highlighted for Older Navigators 8-12)
                            if (ageMode == AgeMode.OLDER_NAVIGATORS_8_12) {
                                val cards = COGNITIVE_REFRAMING_CARDS.filter { it.island == island }
                                if (cards.isNotEmpty()) {
                                    Surface(
                                        shape = RoundedCornerShape(26.dp),
                                        color = WarmCream,
                                        tonalElevation = 2.dp,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(18.dp)) {
                                            Text(
                                                text = "Cognitive Reframing Cards",
                                                style = MaterialTheme.typography.titleLarge,
                                                color = MossInk
                                            )
                                            Text(
                                                text = "Tap any thought card to gently flip it into a kinder, truer thought:",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = SoftStone
                                            )
                                            Spacer(modifier = Modifier.height(10.dp))
                                            cards.forEach { card ->
                                                ReframingFlipCard(
                                                    card = card,
                                                    accentColor = island.accentColor,
                                                    onSpeak = onToggleSpeak
                                                )
                                                Spacer(modifier = Modifier.height(8.dp))
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    else -> {
                        IslandActionPanel(
                            island = island,
                            trustedContacts = trustedContacts,
                            favoriteTrack = favoriteTrack,
                            isAudioPlaying = isAudioPlaying,
                            activeAudioTrack = activeAudioTrack,
                            onToggleAudio = onToggleAudio,
                            onSelectFavoriteTrack = onSelectFavoriteTrack,
                            onPlayChime = onPlayChime,
                            onReadAloud = onToggleSpeak,
                            onOpenParentHub = onOpenParentHub
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Step Navigation Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (currentStep > 0) {
                    OutlinedButton(
                        onClick = { currentStep -= 1 },
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("island_prev_step_button")
                    ) {
                        Text("Previous Step", color = MossInk)
                    }
                }
                Button(
                    onClick = {
                        if (currentStep < 2) {
                            currentStep += 1
                        } else {
                            onCompleteIsland(selectedZones, island.cardRewardId)
                            onPlayChime(659.25)
                            cardUnlockedDialog = true
                        }
                    },
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = island.accentColor),
                    modifier = Modifier
                        .weight(1.4f)
                        .height(52.dp)
                        .testTag("island_next_or_finish_button")
                ) {
                    Text(
                        text = if (currentStep < 2) "Next Step" else "Collect Affirmation Card",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White
                    )
                }
            }

            if (cardUnlockedDialog) {
                val template = ALL_AFFIRMATION_CARDS.find { it.id == island.cardRewardId }
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = WarmCream,
                    tonalElevation = 4.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = "Unlocked card",
                            tint = SageDeep
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "${template?.category?.label ?: "Calm"} Card Unlocked: ${template?.title ?: "Gentle Heart"}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MossInk
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = template?.message ?: "You cared gently for your feelings today.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftStone
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = onBack,
                            colors = ButtonDefaults.buttonColors(containerColor = SageDeep),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Text("Return to Oasis")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun ReframingFlipCard(
    card: ReframingCard,
    accentColor: Color,
    onSpeak: (String) -> Unit
) {
    var flipped by remember { mutableStateOf(false) }
    val bg by animateColorAsState(
        targetValue = if (flipped) accentColor.copy(alpha = 0.16f) else Color(0xFFF3EFE6),
        label = "reframe_bg"
    )

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = bg,
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(20.dp))
            .clickable {
                flipped = !flipped
                onSpeak(if (flipped) card.gentleReframe else card.toughThought)
            }
            .testTag("reframe_card_${card.id}")
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (flipped) "Gentle Reframe" else "Tough Thought (Tap to transform)",
                    style = MaterialTheme.typography.labelMedium,
                    color = accentColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (flipped) card.gentleReframe else card.toughThought,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MossInk
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.Rounded.Flip,
                contentDescription = "Flip reframing card",
                tint = accentColor
            )
        }
    }
}
