package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.model.EmotionIsland
import com.example.ui.theme.CompanionGlow
import com.example.ui.theme.MossInk
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageMist
import com.example.ui.theme.WarmCream
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun CompanionCreature(
    selectedIsland: EmotionIsland?,
    modifier: Modifier = Modifier,
    size: Dp = 148.dp,
    showMoodPill: Boolean = true,
    onTapCompanion: () -> Unit = {}
) {
    var tapped by remember { mutableStateOf(false) }

    val targetShellColor = when (selectedIsland) {
        EmotionIsland.DEPRESSION -> Color(0xFFB4C6DC)
        EmotionIsland.ANXIETY -> Color(0xFFA9D6BE)
        EmotionIsland.SAFETY -> Color(0xFFF0BCA8)
        EmotionIsland.LONELINESS -> Color(0xFFBDC5E4)
        null -> Color(0xFFFCEFD9)
    }

    val targetAuraColor = when (selectedIsland) {
        EmotionIsland.DEPRESSION -> EmotionIsland.DEPRESSION.accentColor.copy(alpha = 0.28f)
        EmotionIsland.ANXIETY -> EmotionIsland.ANXIETY.accentColor.copy(alpha = 0.28f)
        EmotionIsland.SAFETY -> EmotionIsland.SAFETY.accentColor.copy(alpha = 0.28f)
        EmotionIsland.LONELINESS -> EmotionIsland.LONELINESS.accentColor.copy(alpha = 0.28f)
        null -> CompanionGlow.copy(alpha = 0.72f)
    }

    val shellColor by animateColorAsState(targetShellColor, tween(450), label = "shell_color")
    val auraColor by animateColorAsState(targetAuraColor, tween(450), label = "aura_color")

    val infinite = rememberInfiniteTransition(label = "companion_idle")
    val floatOffset by infinite.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float_offset"
    )
    val glowPulse by infinite.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(2600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_pulse"
    )
    val tapScale by animateFloatAsState(
        targetValue = if (tapped) 1.12f else 1f,
        animationSpec = spring(dampingRatio = 0.45f, stiffness = 320f),
        finishedListener = { tapped = false },
        label = "tap_scale"
    )

    val moodText = selectedIsland?.companionMoodLabel ?: "Safe & Calm"

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(size)
                .scale(tapScale)
                .clip(CircleShape)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) {
                    tapped = true
                    onTapCompanion()
                }
                .semantics {
                    contentDescription = "Pebble the Shell Spirit companion, feeling $moodText. Tap for a gentle greeting."
                }
                .testTag("companion_creature")
        ) {
            Canvas(modifier = Modifier.size(size)) {
                val w = this.size.width
                val h = this.size.height
                val cx = w / 2f
                val cy = h / 2f + floatOffset

                // Outer breathing aura
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(auraColor, auraColor.copy(alpha = 0f)),
                        center = Offset(cx, cy),
                        radius = (w * 0.48f) * glowPulse
                    ),
                    radius = (w * 0.48f) * glowPulse,
                    center = Offset(cx, cy)
                )

                // Soft scalloped shell silhouette behind body
                val shellRadius = w * 0.34f
                for (angleDeg in listOf(-42f, -15f, 15f, 42f)) {
                    val rad = Math.toRadians((angleDeg - 90f).toDouble())
                    val ridgeX = cx + (cos(rad) * shellRadius * 0.55f).toFloat()
                    val ridgeY = cy + (sin(rad) * shellRadius * 0.52f).toFloat()
                    drawCircle(
                        color = shellColor.copy(alpha = 0.92f),
                        radius = w * 0.16f,
                        center = Offset(ridgeX, ridgeY)
                    )
                }

                // Main cozy shell body
                drawOval(
                    color = shellColor,
                    topLeft = Offset(cx - w * 0.30f, cy - h * 0.24f),
                    size = Size(w * 0.60f, h * 0.52f)
                )

                // Subtle pearlescent shell highlight
                drawOval(
                    color = Color.White.copy(alpha = 0.42f),
                    topLeft = Offset(cx - w * 0.21f, cy - h * 0.18f),
                    size = Size(w * 0.26f, h * 0.15f)
                )

                // Warm inner spirit face oval
                drawOval(
                    color = WarmCream,
                    topLeft = Offset(cx - w * 0.21f, cy - h * 0.08f),
                    size = Size(w * 0.42f, h * 0.31f)
                )

                // Gentle sprout leaf on top of shell
                val sproutPath = Path().apply {
                    moveTo(cx, cy - h * 0.25f)
                    quadraticTo(cx + w * 0.06f, cy - h * 0.36f, cx + w * 0.13f, cy - h * 0.33f)
                    quadraticTo(cx + w * 0.08f, cy - h * 0.25f, cx, cy - h * 0.25f)
                }
                drawPath(sproutPath, color = SageDeep.copy(alpha = 0.85f))

                // Cheek blushes
                val blushColor = Color(0xFFF2A699).copy(alpha = 0.55f)
                drawCircle(blushColor, radius = w * 0.042f, center = Offset(cx - w * 0.12f, cy + h * 0.10f))
                drawCircle(blushColor, radius = w * 0.042f, center = Offset(cx + w * 0.12f, cy + h * 0.10f))

                // Expressive eyes shifting by emotion
                val eyeY = cy + h * 0.03f
                val leftEyeX = cx - w * 0.082f
                val rightEyeX = cx + w * 0.082f

                when (selectedIsland) {
                    EmotionIsland.DEPRESSION -> {
                        // Soft gentle half-lidded eyes
                        drawArc(
                            color = MossInk,
                            startAngle = 10f,
                            sweepAngle = 160f,
                            useCenter = false,
                            topLeft = Offset(leftEyeX - w * 0.032f, eyeY - h * 0.015f),
                            size = Size(w * 0.064f, h * 0.04f),
                            style = Stroke(width = w * 0.022f, cap = StrokeCap.Round)
                        )
                        drawArc(
                            color = MossInk,
                            startAngle = 10f,
                            sweepAngle = 160f,
                            useCenter = false,
                            topLeft = Offset(rightEyeX - w * 0.032f, eyeY - h * 0.015f),
                            size = Size(w * 0.064f, h * 0.04f),
                            style = Stroke(width = w * 0.022f, cap = StrokeCap.Round)
                        )
                    }
                    EmotionIsland.ANXIETY -> {
                        // Wide curious gentle eyes with sparkle
                        drawCircle(MossInk, radius = w * 0.030f, center = Offset(leftEyeX, eyeY))
                        drawCircle(MossInk, radius = w * 0.030f, center = Offset(rightEyeX, eyeY))
                        drawCircle(Color.White, radius = w * 0.010f, center = Offset(leftEyeX - 2f, eyeY - 2f))
                        drawCircle(Color.White, radius = w * 0.010f, center = Offset(rightEyeX - 2f, eyeY - 2f))
                    }
                    EmotionIsland.SAFETY -> {
                        // Brave steady eyes with tiny warm glint
                        drawCircle(MossInk, radius = w * 0.027f, center = Offset(leftEyeX, eyeY))
                        drawCircle(MossInk, radius = w * 0.027f, center = Offset(rightEyeX, eyeY))
                        drawCircle(Color.White, radius = w * 0.009f, center = Offset(leftEyeX + 2f, eyeY - 2f))
                        drawCircle(Color.White, radius = w * 0.009f, center = Offset(rightEyeX + 2f, eyeY - 2f))
                    }
                    EmotionIsland.LONELINESS -> {
                        // Warm starry upturned crescent eyes
                        drawArc(
                            color = MossInk,
                            startAngle = 195f,
                            sweepAngle = 150f,
                            useCenter = false,
                            topLeft = Offset(leftEyeX - w * 0.028f, eyeY - h * 0.015f),
                            size = Size(w * 0.056f, h * 0.04f),
                            style = Stroke(width = w * 0.022f, cap = StrokeCap.Round)
                        )
                        drawArc(
                            color = MossInk,
                            startAngle = 195f,
                            sweepAngle = 150f,
                            useCenter = false,
                            topLeft = Offset(rightEyeX - w * 0.028f, eyeY - h * 0.015f),
                            size = Size(w * 0.056f, h * 0.04f),
                            style = Stroke(width = w * 0.022f, cap = StrokeCap.Round)
                        )
                    }
                    null -> {
                        // Happy cozy eyes
                        drawCircle(MossInk, radius = w * 0.026f, center = Offset(leftEyeX, eyeY))
                        drawCircle(MossInk, radius = w * 0.026f, center = Offset(rightEyeX, eyeY))
                        drawCircle(Color.White, radius = w * 0.009f, center = Offset(leftEyeX - 2f, eyeY - 2f))
                        drawCircle(Color.White, radius = w * 0.009f, center = Offset(rightEyeX - 2f, eyeY - 2f))
                    }
                }

                // Mouth expression (always gentle, never scary or harsh)
                val mouthY = cy + h * 0.11f
                when (selectedIsland) {
                    EmotionIsland.DEPRESSION -> {
                        drawLine(
                            color = MossInk,
                            start = Offset(cx - w * 0.032f, mouthY + 3f),
                            end = Offset(cx + w * 0.032f, mouthY + 3f),
                            strokeWidth = w * 0.018f,
                            cap = StrokeCap.Round
                        )
                    }
                    EmotionIsland.ANXIETY -> {
                        drawOval(
                            color = MossInk,
                            topLeft = Offset(cx - w * 0.020f, mouthY - 2f),
                            size = Size(w * 0.040f, h * 0.032f),
                            style = Stroke(width = w * 0.016f)
                        )
                    }
                    else -> {
                        drawArc(
                            color = MossInk,
                            startAngle = 15f,
                            sweepAngle = 150f,
                            useCenter = false,
                            topLeft = Offset(cx - w * 0.042f, mouthY - h * 0.015f),
                            size = Size(w * 0.084f, h * 0.048f),
                            style = Stroke(width = w * 0.019f, cap = StrokeCap.Round)
                        )
                    }
                }
            }
        }
        if (showMoodPill) {
            Spacer(modifier = Modifier.height(4.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = WarmCream.copy(alpha = 0.92f),
                tonalElevation = 2.dp
            ) {
                Text(
                    text = "Pebble · $moodText",
                    style = MaterialTheme.typography.labelMedium,
                    color = MossInk,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                )
            }
        }
    }
}
