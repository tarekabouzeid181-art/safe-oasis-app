package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.theme.AnxietyAccent
import com.example.ui.theme.DepressionAccent
import com.example.ui.theme.MossInk
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SafetyGold
import com.example.ui.theme.SoftStone
import com.example.ui.theme.WarmCream
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.sin

/**
 * 1. Blow Out the Candle: Hold to breathe a gentle breeze onto the flame until it turns into warm smoke wisps.
 */
@Composable
fun BlowOutCandleExercise(
    onBreathCompleted: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var isBlowing by remember { mutableStateOf(false) }
    var blowProgress by remember { mutableFloatStateOf(0f) }
    var isExtinguished by remember { mutableStateOf(false) }

    LaunchedEffect(isBlowing, isExtinguished) {
        while (isBlowing && !isExtinguished) {
            delay(50)
            blowProgress = (blowProgress + 0.022f).coerceIn(0f, 1f)
            if (blowProgress >= 1f) {
                isExtinguished = true
                isBlowing = false
                onBreathCompleted()
            }
        }
        while (!isBlowing && !isExtinguished && blowProgress > 0f) {
            delay(60)
            blowProgress = (blowProgress - 0.018f).coerceAtLeast(0f)
        }
    }

    val flicker by rememberInfiniteTransition(label = "candle_flicker").animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(tween(260), RepeatMode.Reverse),
        label = "flicker"
    )

    Surface(
        shape = RoundedCornerShape(26.dp),
        color = WarmCream,
        tonalElevation = 2.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Blow Out the Candle",
                style = MaterialTheme.typography.titleLarge,
                color = MossInk
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (isExtinguished) {
                    "Whoosh... softly blown out. Notice how quiet your breath feels."
                } else {
                    "Press and hold the button below as you breathe out slowly and steadily."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = SoftStone,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))

            Canvas(modifier = Modifier.size(170.dp)) {
                val cx = size.width / 2f
                val baseY = size.height * 0.86f

                // Candle body
                drawRoundRect(
                    color = Color(0xFFF3DEC0),
                    topLeft = Offset(cx - 26f, size.height * 0.48f),
                    size = Size(52f, size.height * 0.38f),
                    cornerRadius = CornerRadius(14f, 14f)
                )
                // Wax drip
                drawRoundRect(
                    color = Color(0xFFFFF4E3),
                    topLeft = Offset(cx - 26f, size.height * 0.48f),
                    size = Size(52f, 20f),
                    cornerRadius = CornerRadius(12f, 12f)
                )
                // Wick
                drawLine(
                    color = MossInk,
                    start = Offset(cx, size.height * 0.48f),
                    end = Offset(cx, size.height * 0.41f),
                    strokeWidth = 5f,
                    cap = StrokeCap.Round
                )

                if (!isExtinguished) {
                    val flameScale = (1f - blowProgress * 0.55f).coerceAtLeast(0.35f)
                    val leanX = if (isBlowing) 12f + flicker * 2f else flicker
                    val flameTopY = size.height * 0.16f + (1f - flameScale) * 28f

                    // Warm glow
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(SafetyGold.copy(alpha = 0.45f * flameScale), Color.Transparent),
                            center = Offset(cx + leanX * 0.4f, size.height * 0.30f),
                            radius = 95f
                        ),
                        radius = 95f,
                        center = Offset(cx + leanX * 0.4f, size.height * 0.30f)
                    )

                    val outerFlame = Path().apply {
                        moveTo(cx, size.height * 0.41f)
                        quadraticTo(cx - 26f * flameScale, size.height * 0.32f, cx + leanX, flameTopY)
                        quadraticTo(cx + 26f * flameScale, size.height * 0.32f, cx, size.height * 0.41f)
                    }
                    drawPath(outerFlame, color = Color(0xFFF5A742))

                    val innerFlame = Path().apply {
                        moveTo(cx, size.height * 0.40f)
                        quadraticTo(cx - 12f * flameScale, size.height * 0.34f, cx + leanX * 0.6f, flameTopY + 18f)
                        quadraticTo(cx + 12f * flameScale, size.height * 0.34f, cx, size.height * 0.40f)
                    }
                    drawPath(innerFlame, color = Color(0xFFFFF0A8))
                } else {
                    // Curling calm smoke wisps
                    val smokePath = Path().apply {
                        moveTo(cx, size.height * 0.40f)
                        cubicTo(
                            cx - 24f, size.height * 0.32f,
                            cx + 28f, size.height * 0.24f,
                            cx - 8f + flicker, size.height * 0.12f
                        )
                    }
                    drawPath(
                        path = smokePath,
                        color = DepressionAccent.copy(alpha = 0.45f),
                        style = Stroke(width = 6f, cap = StrokeCap.Round)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            if (!isExtinguished) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .clip(RoundedCornerShape(50))
                        .background(if (isBlowing) SageDeep else DepressionAccent)
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onPress = {
                                    isBlowing = true
                                    tryAwaitRelease()
                                    isBlowing = false
                                }
                            )
                        }
                        .testTag("blow_candle_hold_button")
                ) {
                    Text(
                        text = if (isBlowing) "Breathing out gently..." else "Hold to Blow Gently",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White
                    )
                }
            } else {
                FilledTonalButton(
                    onClick = {
                        blowProgress = 0f
                        isExtinguished = false
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("relight_candle_button")
                ) {
                    Text("Relight Candle")
                }
            }
        }
    }
}

/**
 * 2. Calm the Wave: Synchronize breath with a rising and falling ocean wave.
 */
@Composable
fun CalmTheWaveExercise(
    modifier: Modifier = Modifier
) {
    var isActive by remember { mutableStateOf(true) }
    val wavePhase by rememberInfiniteTransition(label = "wave_breath").animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 8000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )

    val breathHeight = if (isActive) ((sin(wavePhase) + 1f) * 0.5f) else 0.35f
    val prompt = when {
        !isActive -> "Paused · Tap below whenever you're ready"
        sin(wavePhase) >= 0f -> "Breathe in softly as the wave rises..."
        else -> "Breathe out slowly as the wave settles..."
    }

    Surface(
        shape = RoundedCornerShape(26.dp),
        color = WarmCream,
        tonalElevation = 2.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Calm the Wave",
                style = MaterialTheme.typography.titleLarge,
                color = MossInk
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = prompt,
                style = MaterialTheme.typography.bodyLarge,
                color = AnxietyAccent,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(14.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFEAF4F1))
            ) {
                val w = size.width
                val h = size.height
                val baseLine = h * (0.72f - breathHeight * 0.38f)

                val wavePath = Path().apply {
                    moveTo(0f, h)
                    lineTo(0f, baseLine)
                    val steps = 28
                    for (i in 0..steps) {
                        val x = (i / steps.toFloat()) * w
                        val y = baseLine + sin((i / steps.toFloat()) * 2.5f * PI.toFloat() + wavePhase) * 14f
                        lineTo(x, y)
                    }
                    lineTo(w, h)
                    close()
                }
                drawPath(
                    path = wavePath,
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF7CB4A4), Color(0xFF568D7E))
                    )
                )

                // Soft foam crest
                val crestPath = Path().apply {
                    val steps = 28
                    for (i in 0..steps) {
                        val x = (i / steps.toFloat()) * w
                        val y = baseLine + sin((i / steps.toFloat()) * 2.5f * PI.toFloat() + wavePhase) * 14f
                        if (i == 0) moveTo(x, y) else lineTo(x, y)
                    }
                }
                drawPath(
                    path = crestPath,
                    color = Color.White.copy(alpha = 0.7f),
                    style = Stroke(width = 5f, cap = StrokeCap.Round)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            Button(
                onClick = { isActive = !isActive },
                colors = ButtonDefaults.buttonColors(containerColor = AnxietyAccent),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("wave_toggle_button")
            ) {
                Text(if (isActive) "Pause Wave" else "Resume Wave")
            }
        }
    }
}

/**
 * 3. Inflate the Balloon: Hold gently to expand a floating pastel balloon without popping.
 */
@Composable
fun InflateBalloonExercise(
    onBalloonReleased: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var isHolding by remember { mutableStateOf(false) }
    var fillLevel by remember { mutableFloatStateOf(0.25f) }
    var releasedMessage by remember { mutableStateOf(false) }

    LaunchedEffect(isHolding) {
        if (isHolding) {
            releasedMessage = false
            while (isHolding) {
                delay(40)
                fillLevel = (fillLevel + 0.014f).coerceAtMost(1f)
            }
        } else if (fillLevel > 0.65f) {
            releasedMessage = true
            onBalloonReleased()
            while (!isHolding && fillLevel > 0.25f) {
                delay(45)
                fillLevel = (fillLevel - 0.015f).coerceAtLeast(0.25f)
            }
        }
    }

    val animatedRadius by animateFloatAsState(
        targetValue = 36f + fillLevel * 54f,
        animationSpec = tween(160),
        label = "balloon_radius"
    )

    Surface(
        shape = RoundedCornerShape(26.dp),
        color = WarmCream,
        tonalElevation = 2.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Inflate the Calm Balloon",
                style = MaterialTheme.typography.titleLarge,
                color = MossInk
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (releasedMessage) {
                    "Watch your warm balloon float peacefully—it never pops!"
                } else {
                    "Hold gently as you breathe in. Let go to watch it float!"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = SoftStone,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))

            Canvas(modifier = Modifier.size(180.dp)) {
                val cx = size.width / 2f
                val cy = size.height * 0.45f - (fillLevel * 18f)

                // String
                drawLine(
                    color = SoftStone.copy(alpha = 0.55f),
                    start = Offset(cx, cy + animatedRadius),
                    end = Offset(cx, size.height * 0.94f),
                    strokeWidth = 3f,
                    cap = StrokeCap.Round
                )

                // Pastel balloon glow
                drawCircle(
                    color = Color(0xFFF3C6B8).copy(alpha = 0.25f),
                    radius = animatedRadius * 1.18f,
                    center = Offset(cx, cy)
                )

                // Balloon body
                drawOval(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFFFFE1D6), Color(0xFFE79D88)),
                        center = Offset(cx - animatedRadius * 0.25f, cy - animatedRadius * 0.25f),
                        radius = animatedRadius * 1.4f
                    ),
                    topLeft = Offset(cx - animatedRadius * 0.92f, cy - animatedRadius),
                    size = Size(animatedRadius * 1.84f, animatedRadius * 2.0f)
                )

                // Soft shine
                drawCircle(
                    color = Color.White.copy(alpha = 0.55f),
                    radius = animatedRadius * 0.18f,
                    center = Offset(cx - animatedRadius * 0.35f, cy - animatedRadius * 0.35f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(RoundedCornerShape(50))
                    .background(if (isHolding) SageDeep else Color(0xFFD98872))
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onPress = {
                                isHolding = true
                                tryAwaitRelease()
                                isHolding = false
                            }
                        )
                    }
                    .testTag("inflate_balloon_hold_button")
            ) {
                Text(
                    text = if (isHolding) "Breathing in slowly..." else "Hold to Inflate Balloon",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White
                )
            }
        }
    }
}
