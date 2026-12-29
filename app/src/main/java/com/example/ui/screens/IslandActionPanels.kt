package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PauseCircle
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.local.TrustedContactEntity
import com.example.data.model.CalmingTrack
import com.example.data.model.EmotionIsland
import com.example.data.model.JAR_OF_WARMTH_NOTES
import com.example.data.model.SAFETY_SCRIPTS
import com.example.ui.components.BlowOutCandleExercise
import com.example.ui.components.CalmTheWaveExercise
import com.example.ui.theme.LonelinessStar
import com.example.ui.theme.MossInk
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SoftStone
import com.example.ui.theme.WarmCream

@Composable
fun IslandActionPanel(
    island: EmotionIsland,
    trustedContacts: List<TrustedContactEntity>,
    favoriteTrack: CalmingTrack,
    isAudioPlaying: Boolean,
    activeAudioTrack: CalmingTrack,
    onToggleAudio: (CalmingTrack) -> Unit,
    onSelectFavoriteTrack: (CalmingTrack) -> Unit,
    onPlayChime: (Double) -> Unit,
    onReadAloud: (String) -> Unit,
    onOpenParentHub: () -> Unit
) {
    when (island) {
        EmotionIsland.DEPRESSION -> DepressionActionPanel(onPlayChime = onPlayChime)
        EmotionIsland.ANXIETY -> AnxietyActionPanel(
            favoriteTrack = favoriteTrack,
            isAudioPlaying = isAudioPlaying,
            activeAudioTrack = activeAudioTrack,
            onToggleAudio = onToggleAudio,
            onSelectFavoriteTrack = onSelectFavoriteTrack
        )
        EmotionIsland.SAFETY -> SafetyActionPanel(
            trustedContacts = trustedContacts,
            onReadAloud = onReadAloud,
            onOpenParentHub = onOpenParentHub
        )
        EmotionIsland.LONELINESS -> LonelinessActionPanel(
            trustedContacts = trustedContacts,
            onPlayChime = onPlayChime,
            onReadAloud = onReadAloud
        )
    }
}

@Composable
private fun DepressionActionPanel(
    onPlayChime: (Double) -> Unit
) {
    val litLanterns = remember { mutableStateListOf(false, false, false, false) }
    val lanternWords = listOf("Warmth", "Rest", "Kindness", "Hope")

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Low-effort sensory calming mini-game: Glow Lanterns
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
                Text(
                    text = "Soft Cloud Lanterns",
                    style = MaterialTheme.typography.titleLarge,
                    color = MossInk
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "No rush at all. Tap a cloud lantern whenever you want to glow a gentle word.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftStone,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    lanternWords.forEachIndexed { idx, word ->
                        val lit = litLanterns[idx]
                        val bg by animateColorAsState(
                            targetValue = if (lit) Color(0xFFFFE5AE) else Color(0xFFE7EDF4),
                            label = "lantern_$idx"
                        )
                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = bg,
                            modifier = Modifier
                                .size(width = 72.dp, height = 84.dp)
                                .clip(RoundedCornerShape(22.dp))
                                .clickable {
                                    litLanterns[idx] = !lit
                                    onPlayChime(392.0 + idx * 55.0)
                                }
                                .testTag("lantern_item_$idx")
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.padding(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = "$word lantern",
                                    tint = if (lit) Color(0xFFD4883C) else EmotionIsland.DEPRESSION.accentColor,
                                    modifier = Modifier.size(26.dp)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = word,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MossInk
                                )
                            }
                        }
                    }
                }
            }
        }

        // Step-by-step guided candle breathing
        BlowOutCandleExercise()
    }
}

@Composable
private fun AnxietyActionPanel(
    favoriteTrack: CalmingTrack,
    isAudioPlaying: Boolean,
    activeAudioTrack: CalmingTrack,
    onToggleAudio: (CalmingTrack) -> Unit,
    onSelectFavoriteTrack: (CalmingTrack) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        CalmTheWaveExercise()

        Surface(
            shape = RoundedCornerShape(26.dp),
            color = WarmCream,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.MusicNote,
                        contentDescription = "Calming sounds",
                        tint = EmotionIsland.ANXIETY.accentColor
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Calming Soundscape Player",
                        style = MaterialTheme.typography.titleLarge,
                        color = MossInk
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Pick your favorite soothing sound to listen while you breathe:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftStone
                )
                Spacer(modifier = Modifier.height(12.dp))

                CalmingTrack.entries.forEach { track ->
                    val isThisPlaying = isAudioPlaying && activeAudioTrack == track
                    val isFav = favoriteTrack == track
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = if (isThisPlaying) {
                            EmotionIsland.ANXIETY.accentColor.copy(alpha = 0.18f)
                        } else {
                            Color(0xFFF3F6F3)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable {
                                onSelectFavoriteTrack(track)
                                onToggleAudio(track)
                            }
                            .testTag("audio_track_${track.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (isThisPlaying) Icons.Rounded.PauseCircle else Icons.Rounded.PlayCircle,
                                contentDescription = if (isThisPlaying) "Pause ${track.title}" else "Play ${track.title}",
                                tint = EmotionIsland.ANXIETY.accentColor,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = track.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MossInk
                                )
                                Text(
                                    text = track.subtitle + if (isFav) " · Favorite" else "",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SoftStone
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SafetyActionPanel(
    trustedContacts: List<TrustedContactEntity>,
    onReadAloud: (String) -> Unit,
    onOpenParentHub: () -> Unit
) {
    val context = LocalContext.current

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Empowering Safety Scripts
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = WarmCream,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Shield,
                        contentDescription = "Safety scripts",
                        tint = EmotionIsland.SAFETY.accentColor
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Your Safety Truths",
                        style = MaterialTheme.typography.titleLarge,
                        color = MossInk
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                SAFETY_SCRIPTS.forEachIndexed { idx, script ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = EmotionIsland.SAFETY.bgColor.copy(alpha = 0.7f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onReadAloud(script) }
                            .testTag("safety_script_$idx")
                    ) {
                        Text(
                            text = script,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MossInk,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        // Circle of Trust Quick-Call & Safety List
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = WarmCream,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Circle of Trust",
                    style = MaterialTheme.typography.titleLarge,
                    color = MossInk
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Safe adults and helpers set up by your parent or caregiver. Tap Call to open your phone dialer.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftStone
                )
                Spacer(modifier = Modifier.height(12.dp))

                if (trustedContacts.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color(0xFFF6EFE9),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "No trusted contacts added yet. A parent or guardian can add safe adults in the Parent Hub.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MossInk,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            FilledTonalButton(
                                onClick = onOpenParentHub,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("add_trusted_contact_from_safety")
                            ) {
                                Text("Set Up in Parent Hub")
                            }
                        }
                    }
                } else {
                    trustedContacts.forEach { contact ->
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = Color(0xFFF8F2EC),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(Color(contact.colorTagHex))
                                ) {
                                    Text(
                                        text = contact.name.take(1).uppercase(),
                                        style = MaterialTheme.typography.titleLarge,
                                        color = Color.White
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = contact.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MossInk
                                    )
                                    Text(
                                        text = "${contact.relationship} · ${contact.phoneNumber}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SoftStone
                                    )
                                }
                                Button(
                                    onClick = {
                                        val intent = Intent(Intent.ACTION_DIAL).apply {
                                            data = Uri.parse("tel:${contact.phoneNumber}")
                                        }
                                        runCatching { context.startActivity(intent) }
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = EmotionIsland.SAFETY.accentColor
                                    ),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("dial_contact_${contact.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Call,
                                        contentDescription = "Call ${contact.name}",
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Call")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LonelinessActionPanel(
    trustedContacts: List<TrustedContactEntity>,
    onPlayChime: (Double) -> Unit,
    onReadAloud: (String) -> Unit
) {
    var noteIndex by remember { mutableIntStateOf(0) }
    val currentNote = JAR_OF_WARMTH_NOTES[noteIndex % JAR_OF_WARMTH_NOTES.size]
    val twinkle by rememberInfiniteTransition(label = "jar_twinkle").animateFloat(
        initialValue = 0.65f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1500), RepeatMode.Reverse),
        label = "twinkle"
    )

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Jar of Warmth
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = WarmCream,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Jar of Warmth",
                    style = MaterialTheme.typography.titleLarge,
                    color = MossInk
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Tap the glowing jar to pull out a warm reminder whenever you feel alone.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftStone,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(14.dp))

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(150.dp)
                        .clip(RoundedCornerShape(30.dp))
                        .background(Color(0xFFEDF0FA))
                        .clickable {
                            noteIndex = (noteIndex + 1) % JAR_OF_WARMTH_NOTES.size
                            onPlayChime(587.33)
                        }
                        .testTag("jar_of_warmth_button")
                ) {
                    Canvas(modifier = Modifier.size(120.dp)) {
                        val w = size.width
                        val h = size.height
                        // Jar lid
                        drawRoundRect(
                            color = Color(0xFFD2B48C),
                            topLeft = Offset(w * 0.25f, h * 0.08f),
                            size = androidx.compose.ui.geometry.Size(w * 0.50f, h * 0.12f),
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(14f, 14f)
                        )
                        // Jar glass
                        drawRoundRect(
                            color = Color(0xFFD7E1F5),
                            topLeft = Offset(w * 0.16f, h * 0.20f),
                            size = androidx.compose.ui.geometry.Size(w * 0.68f, h * 0.72f),
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(28f, 28f)
                        )
                        // Warm floating stars inside
                        val stars = listOf(
                            Offset(w * 0.36f, h * 0.45f),
                            Offset(w * 0.60f, h * 0.38f),
                            Offset(w * 0.48f, h * 0.62f),
                            Offset(w * 0.35f, h * 0.76f),
                            Offset(w * 0.64f, h * 0.72f)
                        )
                        stars.forEachIndexed { i, pt ->
                            drawCircle(
                                color = LonelinessStar.copy(alpha = twinkle),
                                radius = if (i % 2 == 0) 11f else 8f,
                                center = pt
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                AnimatedContent(targetState = currentNote, label = "warmth_note") { note ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color(0xFFFFF6DC),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onReadAloud(note) }
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = "Warm note",
                                tint = Color(0xFFD99B26)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = note,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MossInk
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                val reachOutTip = if (trustedContacts.isNotEmpty()) {
                    "Idea: Share a hello or sit near ${trustedContacts.first().name} today."
                } else {
                    "Idea: Share a wave, drawing, or hello with a safe family member, teacher, or friend."
                }
                Text(
                    text = reachOutTip,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SageDeep,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
