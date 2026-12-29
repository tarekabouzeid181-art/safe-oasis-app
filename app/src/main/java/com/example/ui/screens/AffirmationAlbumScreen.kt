package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.local.UnlockedCardEntity
import com.example.data.model.ALL_AFFIRMATION_CARDS
import com.example.ui.components.OasisTopBar
import com.example.ui.theme.MossInk
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.SageSoft
import com.example.ui.theme.SoftStone
import com.example.ui.theme.WarmCream

@Composable
fun AffirmationAlbumScreen(
    unlockedCards: List<UnlockedCardEntity>,
    isSpeaking: Boolean,
    onToggleSpeak: (String) -> Unit,
    onBack: () -> Unit
) {
    val unlockedIds = unlockedCards.map { it.cardId }.toSet()
    val summarySpeech = "Affirmation Card Album. You have collected ${unlockedCards.size} of ${ALL_AFFIRMATION_CARDS.size} gentle cards. " +
        "There are never any streaks or scores here—every visit counts."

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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OasisTopBar(
                title = "Affirmation Cards",
                onBack = onBack,
                textToRead = summarySpeech,
                isSpeaking = isSpeaking,
                onToggleSpeak = onToggleSpeak,
                accentColor = SageDeep
            )

            Surface(
                shape = RoundedCornerShape(22.dp),
                color = WarmCream,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Collect Calm, Focus, and Courage cards by exploring Islands and Activities. No timers, streaks, or points.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftStone,
                    modifier = Modifier.padding(14.dp)
                )
            }

            ALL_AFFIRMATION_CARDS.forEach { card ->
                val isUnlocked = unlockedIds.contains(card.id)
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = if (isUnlocked) WarmCream else WarmCream.copy(alpha = 0.65f),
                    tonalElevation = if (isUnlocked) 3.dp else 0.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isUnlocked) card.category.color else Color(0xFFD9DFD4)
                        ) {
                            Icon(
                                imageVector = if (isUnlocked) Icons.Rounded.AutoAwesome else Icons.Rounded.LockOpen,
                                contentDescription = card.title,
                                tint = if (isUnlocked) Color.White else SoftStone,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${card.category.label} · ${card.title}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MossInk
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isUnlocked) card.message else "Explore ${card.sourceLabel} to unlock this gentle card.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SoftStone
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
