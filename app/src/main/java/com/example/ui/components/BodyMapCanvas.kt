package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BodyZone
import com.example.ui.theme.MossInk
import com.example.ui.theme.SoftStone
import com.example.ui.theme.WarmCream

@Composable
fun InteractiveBodyMap(
    selectedZones: Set<BodyZone>,
    accentColor: Color,
    onToggleZone: (BodyZone) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Gentle friendly silhouette with glowing somatic spots
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(width = 148.dp, height = 246.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(WarmCream.copy(alpha = 0.85f))
                .padding(8.dp)
        ) {
            Canvas(modifier = Modifier.size(width = 130.dp, height = 226.dp)) {
                val w = size.width
                val h = size.height
                val cx = w / 2f
                val silhouetteColor = Color(0xFFDCE4D6)

                // Head
                drawCircle(
                    color = silhouetteColor,
                    radius = w * 0.19f,
                    center = Offset(cx, h * 0.14f)
                )
                // Torso & shoulders
                drawRoundRect(
                    color = silhouetteColor,
                    topLeft = Offset(cx - w * 0.27f, h * 0.27f),
                    size = Size(w * 0.54f, h * 0.36f),
                    cornerRadius = CornerRadius(26f, 26f)
                )
                // Arms
                drawRoundRect(
                    color = silhouetteColor,
                    topLeft = Offset(cx - w * 0.40f, h * 0.29f),
                    size = Size(w * 0.13f, h * 0.30f),
                    cornerRadius = CornerRadius(18f, 18f)
                )
                drawRoundRect(
                    color = silhouetteColor,
                    topLeft = Offset(cx + w * 0.27f, h * 0.29f),
                    size = Size(w * 0.13f, h * 0.30f),
                    cornerRadius = CornerRadius(18f, 18f)
                )
                // Legs
                drawRoundRect(
                    color = silhouetteColor,
                    topLeft = Offset(cx - w * 0.22f, h * 0.61f),
                    size = Size(w * 0.18f, h * 0.33f),
                    cornerRadius = CornerRadius(18f, 18f)
                )
                drawRoundRect(
                    color = silhouetteColor,
                    topLeft = Offset(cx + w * 0.04f, h * 0.61f),
                    size = Size(w * 0.18f, h * 0.33f),
                    cornerRadius = CornerRadius(18f, 18f)
                )

                val zonePositions = mapOf(
                    BodyZone.HEAD to Offset(cx, h * 0.14f),
                    BodyZone.SHOULDERS to Offset(cx - w * 0.26f, h * 0.33f),
                    BodyZone.CHEST to Offset(cx, h * 0.39f),
                    BodyZone.TUMMY to Offset(cx, h * 0.52f),
                    BodyZone.LEGS to Offset(cx, h * 0.77f)
                )

                zonePositions.forEach { (zone, pos) ->
                    val active = selectedZones.contains(zone)
                    if (active) {
                        drawCircle(
                            color = accentColor.copy(alpha = 0.28f),
                            radius = w * 0.14f,
                            center = pos
                        )
                    }
                    drawCircle(
                        color = if (active) accentColor else Color.White,
                        radius = if (active) w * 0.07f else w * 0.05f,
                        center = pos
                    )
                    if (!active) {
                        drawCircle(
                            color = accentColor.copy(alpha = 0.6f),
                            radius = w * 0.026f,
                            center = pos
                        )
                    }
                }
            }
        }

        // Tactile body-zone buttons (guaranteed 48dp+ accessible targets)
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            BodyZone.entries.forEach { zone ->
                val isSelected = selectedZones.contains(zone)
                val bg by animateColorAsState(
                    if (isSelected) accentColor.copy(alpha = 0.22f) else WarmCream,
                    label = "zone_bg_${zone.id}"
                )
                val borderCol by animateColorAsState(
                    if (isSelected) accentColor else Color.Transparent,
                    label = "zone_border_${zone.id}"
                )
                val scale by animateFloatAsState(
                    if (isSelected) 1.02f else 1f,
                    animationSpec = spring(),
                    label = "zone_scale_${zone.id}"
                )

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = bg,
                    modifier = Modifier
                        .fillMaxWidth()
                        .scale(scale)
                        .minimumInteractiveComponentSize()
                        .border(2.dp, borderCol, RoundedCornerShape(16.dp))
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onToggleZone(zone) }
                        .testTag("body_zone_${zone.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) accentColor else accentColor.copy(alpha = 0.35f))
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = zone.label,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MossInk
                            )
                            Text(
                                text = zone.sensationHint,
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
