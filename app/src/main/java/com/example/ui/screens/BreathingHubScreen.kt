package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.components.BlowOutCandleExercise
import com.example.ui.components.CalmTheWaveExercise
import com.example.ui.components.InflateBalloonExercise
import com.example.ui.components.OasisTopBar
import com.example.ui.theme.AnxietyAccent
import com.example.ui.theme.AnxietyMint
import com.example.ui.theme.MossInk
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SoftStone
import com.example.ui.theme.WarmCream

@Composable
fun BreathingHubScreen(
    isSpeaking: Boolean,
    onToggleSpeak: (String) -> Unit,
    onUnlockCalmWaveCard: () -> Unit,
    onBack: () -> Unit
) {
    var unlockedMessage by remember { mutableStateOf(false) }
    val speech = "Welcome to the Breathing Studio. There are no timers, scores, or rushes here. " +
        "Try Blow Out the Candle, Calm the Wave, or Inflate the Calm Balloon whenever your body needs a pause."

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(AnxietyMint, Color(0xFFD6EADF))))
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
                title = "Breathing Studio",
                onBack = onBack,
                textToRead = speech,
                isSpeaking = isSpeaking,
                onToggleSpeak = onToggleSpeak,
                accentColor = AnxietyAccent
            )

            Surface(
                shape = RoundedCornerShape(22.dp),
                color = WarmCream.copy(alpha = 0.92f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "3 gentle breathing games · No timers, no scores, no mistakes.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = SoftStone,
                    modifier = Modifier.padding(14.dp)
                )
            }

            BlowOutCandleExercise(
                onBreathCompleted = {
                    onUnlockCalmWaveCard()
                    unlockedMessage = true
                }
            )
            CalmTheWaveExercise()
            InflateBalloonExercise(
                onBalloonReleased = {
                    onUnlockCalmWaveCard()
                    unlockedMessage = true
                }
            )

            Button(
                onClick = {
                    onUnlockCalmWaveCard()
                    unlockedMessage = true
                },
                colors = ButtonDefaults.buttonColors(containerColor = SageDeep),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("collect_breathing_card_button")
            ) {
                Text(
                    text = if (unlockedMessage) "Ocean Breath Friend Card Saved!" else "Save Calm Card to Album",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
