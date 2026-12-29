package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.StopCircle
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.MossInk
import com.example.ui.theme.SageDeep
import com.example.ui.theme.WarmCream

@Composable
fun ReadAloudButton(
    textToRead: String,
    isSpeaking: Boolean,
    onToggleSpeak: (String) -> Unit,
    modifier: Modifier = Modifier,
    accentColor: Color = SageDeep,
    compact: Boolean = false
) {
    val pulseTransition = rememberInfiniteTransition(label = "tts_pulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isSpeaking) 1.07f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(650),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )
    val containerColor by animateColorAsState(
        targetValue = if (isSpeaking) accentColor else WarmCream.copy(alpha = 0.92f),
        label = "tts_bg"
    )
    val contentColor by animateColorAsState(
        targetValue = if (isSpeaking) Color.White else accentColor,
        label = "tts_fg"
    )

    FilledTonalButton(
        onClick = { onToggleSpeak(textToRead) },
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        contentPadding = if (compact) {
            PaddingValues(horizontal = 14.dp, vertical = 10.dp)
        } else {
            PaddingValues(horizontal = 18.dp, vertical = 12.dp)
        },
        modifier = modifier
            .minimumInteractiveComponentSize()
            .scale(pulseScale)
            .testTag("read_aloud_button")
    ) {
        Icon(
            imageVector = if (isSpeaking) Icons.Rounded.StopCircle else Icons.AutoMirrored.Rounded.VolumeUp,
            contentDescription = if (isSpeaking) {
                stringResource(R.string.stop_reading)
            } else {
                stringResource(R.string.read_aloud)
            },
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = if (isSpeaking) "Stop Voice" else "Read Aloud",
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1
        )
    }
}

@Composable
fun OasisTopBar(
    title: String,
    onBack: () -> Unit,
    textToRead: String,
    isSpeaking: Boolean,
    onToggleSpeak: (String) -> Unit,
    accentColor: Color = SageDeep,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            IconButton(
                onClick = onBack,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = WarmCream.copy(alpha = 0.88f),
                    contentColor = MossInk
                ),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.back)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MossInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        ReadAloudButton(
            textToRead = textToRead,
            isSpeaking = isSpeaking,
            onToggleSpeak = onToggleSpeak,
            accentColor = accentColor,
            compact = true
        )
    }
}
