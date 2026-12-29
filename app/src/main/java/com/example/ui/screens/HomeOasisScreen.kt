package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.CollectionsBookmark
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.NightsStay
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AgeMode
import com.example.data.model.EmotionIsland
import com.example.data.model.FOUNDATIONAL_FEELINGS_4_7
import com.example.data.model.FoundationalFeeling
import com.example.ui.components.CompanionCreature
import com.example.ui.components.ReadAloudButton
import com.example.ui.theme.MossInk
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SageSoft
import com.example.ui.theme.SoftStone
import com.example.ui.theme.WarmCream
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun HomeOasisScreen(
    ageMode: AgeMode,
    focusedIsland: EmotionIsland?,
    unlockedCardCount: Int,
    showBreakBanner: Boolean,
    isSpeaking: Boolean,
    onToggleSpeak: (String) -> Unit,
    onSelectAgeMode: (AgeMode) -> Unit,
    onOpenIsland: (EmotionIsland) -> Unit,
    onHoverFocusIsland: (EmotionIsland?) -> Unit,
    onPlaySensoryChime: (Double) -> Unit,
    onOpenBreathingStudio: () -> Unit,
    onOpenGarden: () -> Unit,
    onOpenCityOfKindness: () -> Unit,
    onOpenSleepJourney: () -> Unit,
    onOpenAlbum: () -> Unit,
    onOpenParentHub: () -> Unit,
    onDismissBreakBanner: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var selectedSensoryFeeling by remember { mutableStateOf<FoundationalFeeling?>(null) }

    val homeReadAloudText = buildString {
        append("Welcome to your Safe Oasis. Tap any of the four islands around Pebble the shell spirit to explore a feeling: ")
        append("Heavy Cloud for sadness or depression, Flutter Breeze for worry or anxiety, ")
        append("Safe Harbor for safety and trusted adults, and Starlight Cove for loneliness. ")
        if (ageMode == AgeMode.EARLY_EXPLORERS_4_7) {
            append("You can also tap Joy, Sadness, Anger, Fear, or Shame below for gentle sensory chimes.")
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(SageSoft, SagePrimary, Color(0xFFA2B68E))
                )
            )
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Controls Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.headlineMedium,
                        color = WarmCream
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    // Quick Age Track Preview Toggle
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = WarmCream.copy(alpha = 0.92f),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50))
                            .clickable {
                                val next = if (ageMode == AgeMode.OLDER_NAVIGATORS_8_12) {
                                    AgeMode.EARLY_EXPLORERS_4_7
                                } else {
                                    AgeMode.OLDER_NAVIGATORS_8_12
                                }
                                onSelectAgeMode(next)
                            }
                            .testTag("age_mode_toggle")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SwapHoriz,
                                contentDescription = "Switch age mode",
                                tint = SageDeep,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = ageMode.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = MossInk
                            )
                        }
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ReadAloudButton(
                        textToRead = homeReadAloudText,
                        isSpeaking = isSpeaking,
                        onToggleSpeak = onToggleSpeak,
                        compact = true
                    )
                    IconButton(
                        onClick = onOpenParentHub,
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = WarmCream.copy(alpha = 0.92f),
                            contentColor = SageDeep
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("parent_hub_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = stringResource(R.string.parent_hub)
                        )
                    }
                }
            }

            AnimatedVisibility(visible = showBreakBanner) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = WarmCream,
                    tonalElevation = 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WbSunny,
                            contentDescription = "Break reminder",
                            tint = SageDeep
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Gentle check-in: Ready to stretch, sip water, or chat with a grown-up?",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MossInk,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = onDismissBreakBanner) {
                            Text("Okay")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Diamond-Grid Navigation Around Central Companion Creature
            Surface(
                shape = RoundedCornerShape(32.dp),
                color = WarmCream.copy(alpha = 0.24f),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // TOP: Depression Island
                    IslandDiamondButton(
                        island = EmotionIsland.DEPRESSION,
                        icon = Icons.Rounded.Cloud,
                        isFocused = focusedIsland == EmotionIsland.DEPRESSION,
                        onClick = {
                            onHoverFocusIsland(EmotionIsland.DEPRESSION)
                            scope.launch {
                                delay(160)
                                onOpenIsland(EmotionIsland.DEPRESSION)
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // MIDDLE ROW: Left (Loneliness) + Center (Companion) + Right (Anxiety)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            IslandDiamondButton(
                                island = EmotionIsland.LONELINESS,
                                icon = Icons.Rounded.NightsStay,
                                isFocused = focusedIsland == EmotionIsland.LONELINESS,
                                onClick = {
                                    onHoverFocusIsland(EmotionIsland.LONELINESS)
                                    scope.launch {
                                        delay(160)
                                        onOpenIsland(EmotionIsland.LONELINESS)
                                    }
                                }
                            )
                        }

                        CompanionCreature(
                            selectedIsland = focusedIsland,
                            size = 136.dp,
                            onTapCompanion = {
                                onHoverFocusIsland(null)
                                onPlaySensoryChime(523.25)
                                onToggleSpeak("Hi friend, I'm Pebble. Take all the time you need. Every feeling is welcome here.")
                            },
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )

                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            IslandDiamondButton(
                                island = EmotionIsland.ANXIETY,
                                icon = Icons.Rounded.Air,
                                isFocused = focusedIsland == EmotionIsland.ANXIETY,
                                onClick = {
                                    onHoverFocusIsland(EmotionIsland.ANXIETY)
                                    scope.launch {
                                        delay(160)
                                        onOpenIsland(EmotionIsland.ANXIETY)
                                    }
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // BOTTOM: Safety / Abuse Island
                    IslandDiamondButton(
                        island = EmotionIsland.SAFETY,
                        icon = Icons.Rounded.Shield,
                        isFocused = focusedIsland == EmotionIsland.SAFETY,
                        onClick = {
                            onHoverFocusIsland(EmotionIsland.SAFETY)
                            scope.launch {
                                delay(160)
                                onOpenIsland(EmotionIsland.SAFETY)
                            }
                        }
                    )
                }
            }

            // Ages 4-7 Early Explorers: 5 Foundational Feelings & Tap-and-Play Sensory Chimes
            AnimatedVisibility(visible = ageMode == AgeMode.EARLY_EXPLORERS_4_7) {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = WarmCream,
                    tonalElevation = 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 14.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Early Explorers · 5 Big Feelings",
                            style = MaterialTheme.typography.titleMedium,
                            color = MossInk
                        )
                        Text(
                            text = "Tap a feeling bubble to hear its gentle sound and body tip:",
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftStone
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(FOUNDATIONAL_FEELINGS_4_7.indices.toList()) { idx ->
                                val feeling = FOUNDATIONAL_FEELINGS_4_7[idx]
                                val selected = selectedSensoryFeeling?.id == feeling.id
                                Surface(
                                    shape = RoundedCornerShape(20.dp),
                                    color = if (selected) feeling.color.copy(alpha = 0.5f) else feeling.color.copy(alpha = 0.25f),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .border(
                                            width = if (selected) 2.dp else 0.dp,
                                            color = if (selected) MossInk else Color.Transparent,
                                            shape = RoundedCornerShape(20.dp)
                                        )
                                        .clip(RoundedCornerShape(20.dp))
                                        .clickable {
                                            selectedSensoryFeeling = feeling
                                            val pitches = listOf(523.25, 349.23, 392.00, 440.00, 493.88)
                                            onPlaySensoryChime(pitches[idx % pitches.size])
                                        }
                                        .testTag("sensory_feeling_${feeling.id}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(14.dp)
                                                .clip(CircleShape)
                                                .background(feeling.color)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = feeling.name,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MossInk
                                        )
                                    }
                                }
                            }
                        }

                        selectedSensoryFeeling?.let { active ->
                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = active.color.copy(alpha = 0.2f)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = active.buddyLine,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MossInk
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = active.bodyTip,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SoftStone
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    ReadAloudButton(
                                        textToRead = "${active.name}. ${active.buddyLine} ${active.bodyTip}",
                                        isSpeaking = isSpeaking,
                                        onToggleSpeak = onToggleSpeak,
                                        compact = true
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Oasis Activities & Co-Play Trail
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Calm Activities & Co-Play",
                    style = MaterialTheme.typography.titleLarge,
                    color = WarmCream
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = WarmCream.copy(alpha = 0.9f),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(50))
                        .clickable { onOpenAlbum() }
                        .testTag("open_album_pill")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CollectionsBookmark,
                            contentDescription = "Affirmation cards",
                            tint = SageDeep,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "$unlockedCardCount Cards",
                            style = MaterialTheme.typography.labelMedium,
                            color = MossInk
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            LazyRow(
                contentPadding = PaddingValues(end = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                item {
                    ActivityTrailCard(
                        title = "Breathing Studio",
                        subtitle = "Candle, Wave & Balloon",
                        icon = Icons.Rounded.Spa,
                        accent = Color(0xFF5C8D76),
                        tag = "activity_breathing",
                        onClick = onOpenBreathingStudio
                    )
                }
                item {
                    ActivityTrailCard(
                        title = "Garden of Trust",
                        subtitle = "Grow strength seeds",
                        icon = Icons.Rounded.LocalFlorist,
                        accent = SageDeep,
                        tag = "activity_garden",
                        onClick = onOpenGarden
                    )
                }
                item {
                    ActivityTrailCard(
                        title = "City of Kindness",
                        subtitle = "Co-play empathy",
                        icon = Icons.Rounded.Favorite,
                        accent = Color(0xFFC86D55),
                        tag = "activity_kindness",
                        onClick = onOpenCityOfKindness
                    )
                }
                item {
                    ActivityTrailCard(
                        title = "Sleep Journey",
                        subtitle = "Bedtime wind-down",
                        icon = Icons.Rounded.Bedtime,
                        accent = Color(0xFF5C6B9C),
                        tag = "activity_sleep",
                        onClick = onOpenSleepJourney
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun IslandDiamondButton(
    island: EmotionIsland,
    icon: ImageVector,
    isFocused: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed || isFocused) 1.08f else 1f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 340f),
        label = "island_scale_${island.id}"
    )

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = island.cardColor,
        tonalElevation = 4.dp,
        shadowElevation = 4.dp,
        modifier = Modifier
            .width(114.dp)
            .scale(scale)
            .minimumInteractiveComponentSize()
            .border(
                width = if (isFocused) 2.5.dp else 1.dp,
                color = if (isFocused) island.accentColor else Color.White.copy(alpha = 0.8f),
                shape = RoundedCornerShape(24.dp)
            )
            .clip(RoundedCornerShape(24.dp))
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
            .testTag("island_button_${island.id}")
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(island.accentColor.copy(alpha = 0.16f))
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = island.title,
                    tint = island.accentColor,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = island.shortTitle,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MossInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = island.feelingWord,
                style = MaterialTheme.typography.bodyMedium,
                color = SoftStone,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ActivityTrailCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    tag: String,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.05f else 1f,
        animationSpec = spring(),
        label = "trail_scale_$tag"
    )

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = WarmCream,
        tonalElevation = 3.dp,
        modifier = Modifier
            .width(164.dp)
            .scale(scale)
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(24.dp))
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
            .testTag(tag)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.16f))
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MossInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = SoftStone,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
