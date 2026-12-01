package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.GuideCategory
import com.example.data.GuideItem
import com.example.data.PinCategory
import com.example.data.WeaponStats
import com.example.ui.theme.CategoryActivityColor
import com.example.ui.theme.CategoryCardColor
import com.example.ui.theme.CategoryCustomPinColor
import com.example.ui.theme.CategoryEasterEggColor
import com.example.ui.theme.CategoryMissionColor
import com.example.ui.theme.CategoryWeaponColor
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.SunsetGold
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.ViceOutline
import com.example.ui.theme.ViceSurfaceElevated
import com.example.ui.theme.ViceSurfaceHighest

fun GuideCategory.accentColor(): Color = when (this) {
    GuideCategory.MISSION -> CategoryMissionColor
    GuideCategory.EASTER_EGG -> CategoryEasterEggColor
    GuideCategory.WEAPON -> CategoryWeaponColor
    GuideCategory.CARD -> CategoryCardColor
    GuideCategory.ACTIVITY -> CategoryActivityColor
}

fun GuideCategory.icon(): ImageVector = when (this) {
    GuideCategory.MISSION -> Icons.Filled.Flag
    GuideCategory.EASTER_EGG -> Icons.Filled.AutoAwesome
    GuideCategory.WEAPON -> Icons.Filled.GpsFixed
    GuideCategory.CARD -> Icons.Filled.Style
    GuideCategory.ACTIVITY -> Icons.Filled.EmojiEvents
}

fun PinCategory.accentColor(): Color = when (this) {
    PinCategory.MISSION -> CategoryMissionColor
    PinCategory.EASTER_EGG -> CategoryEasterEggColor
    PinCategory.WEAPON -> CategoryWeaponColor
    PinCategory.CARD -> CategoryCardColor
    PinCategory.CUSTOM -> CategoryCustomPinColor
}

fun PinCategory.icon(): ImageVector = when (this) {
    PinCategory.MISSION -> Icons.Filled.Flag
    PinCategory.EASTER_EGG -> Icons.Filled.AutoAwesome
    PinCategory.WEAPON -> Icons.Filled.GpsFixed
    PinCategory.CARD -> Icons.Filled.Style
    PinCategory.CUSTOM -> Icons.Filled.Place
}

@Composable
fun LiveSyncBadge(
    isSynced: Boolean,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "live_sync_pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_alpha"
    )
    val dotColor = if (isSynced) MintSuccess else SunsetGold

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = ViceSurfaceHighest.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, dotColor.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .alpha(pulseAlpha)
                    .clip(CircleShape)
                    .background(dotColor)
            )
            Text(
                text = if (isSynced) "TEMPO REAL" else "A CARREGAR...",
                style = MaterialTheme.typography.labelSmall,
                color = dotColor
            )
        }
    }
}

@Composable
fun RarityPill(
    label: String,
    modifier: Modifier = Modifier
) {
    val color = when (label.uppercase()) {
        "LENDÁRIA" -> SunsetGold
        "ÉPICA" -> NeonMagenta
        else -> NeonCyan
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(6.dp),
        color = color.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.55f))
    ) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = color,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
        )
    }
}

@Composable
fun GuideItemCard(
    item: GuideItem,
    completed: Boolean,
    hasNotes: Boolean,
    onCardClick: () -> Unit,
    onToggleCompleted: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = item.category.accentColor()
    val borderColor by animateColorAsState(
        targetValue = if (completed) MintSuccess.copy(alpha = 0.55f) else ViceOutline,
        label = "card_border"
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("guide_card_${item.id}")
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onCardClick),
        shape = MaterialTheme.shapes.medium,
        color = if (completed) ViceSurfaceElevated.copy(alpha = 0.72f) else ViceSurfaceElevated,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left neon stripe
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(104.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = if (completed) {
                                listOf(MintSuccess, MintSuccess.copy(alpha = 0.4f))
                            } else {
                                listOf(accent, accent.copy(alpha = 0.3f))
                            }
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 14.dp, top = 12.dp, bottom = 12.dp, end = 6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = item.numberCode,
                        style = MaterialTheme.typography.labelMedium,
                        color = accent,
                        fontWeight = FontWeight.Bold
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = ViceSurfaceHighest
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = null,
                                tint = TextSecondary,
                                modifier = Modifier.size(11.dp)
                            )
                            Text(
                                text = item.district.displayName,
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                    }
                    if (item.rarityLabel != null) {
                        RarityPill(label = item.rarityLabel)
                    }
                }

                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (completed) TextSecondary else MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (item.category == GuideCategory.MISSION) {
                        Row(horizontalArrangement = Arrangement.spacedBy(1.dp)) {
                            repeat(5) { idx ->
                                Icon(
                                    imageVector = Icons.Filled.Star,
                                    contentDescription = null,
                                    tint = if (idx < item.difficulty) SunsetGold else ViceOutline,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = item.triggerCondition ?: item.reward,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (item.triggerCondition != null) NeonCyan else MintSuccess,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (hasNotes) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = NeonCyan.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = "NOTA",
                                style = MaterialTheme.typography.labelSmall,
                                color = NeonCyan,
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                            )
                        }
                    }
                }

                if (item.weaponStats != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    MiniWeaponStatRow(stats = item.weaponStats)
                }
            }

            IconButton(
                onClick = onToggleCompleted,
                modifier = Modifier
                    .padding(end = 6.dp)
                    .minimumInteractiveComponentSize()
                    .testTag("toggle_complete_${item.id}")
            ) {
                Icon(
                    imageVector = if (completed) Icons.Filled.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                    contentDescription = if (completed) "Marcar como pendente" else "Marcar como concluído",
                    tint = if (completed) MintSuccess else TextMuted,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Composable
private fun MiniWeaponStatRow(stats: WeaponStats) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "DANO ${stats.damage}",
            style = MaterialTheme.typography.labelSmall,
            color = CategoryWeaponColor
        )
        Text(
            text = "CAD ${stats.fireRate}",
            style = MaterialTheme.typography.labelSmall,
            color = NeonCyan
        )
        Text(
            text = "ALC ${stats.range}",
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary
        )
    }
}

@Composable
fun WeaponStatsBlock(
    stats: WeaponStats,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = ViceSurfaceElevated,
        border = BorderStroke(1.dp, CategoryWeaponColor.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "ESTATÍSTICAS TÁTICAS",
                style = MaterialTheme.typography.labelMedium,
                color = CategoryWeaponColor
            )
            StatBarRow(label = "Dano", value = stats.damage, barColor = NeonMagenta)
            StatBarRow(label = "Cadência", value = stats.fireRate, barColor = CategoryWeaponColor)
            StatBarRow(label = "Alcance", value = stats.range, barColor = NeonCyan)
            StatBarRow(label = "Precisão", value = stats.accuracy, barColor = MintSuccess)
        }
    }
}

@Composable
private fun StatBarRow(
    label: String,
    value: Int,
    barColor: Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
            Text(
                text = "$value / 100",
                style = MaterialTheme.typography.labelSmall,
                color = barColor
            )
        }
        LinearProgressIndicator(
            progress = { (value / 100f).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = barColor,
            trackColor = ViceSurfaceHighest
        )
    }
}
