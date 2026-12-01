package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.GuideCategory
import com.example.data.GuideItem
import com.example.data.ProgressEntry
import com.example.ui.components.RarityPill
import com.example.ui.components.WeaponStatsBlock
import com.example.ui.components.accentColor
import com.example.ui.components.icon
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.SunsetGold
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.ViceObsidian
import com.example.ui.theme.ViceOutline
import com.example.ui.theme.ViceSurfaceElevated
import com.example.ui.theme.ViceSurfaceHighest
import java.util.Locale

@Composable
fun GuideDetailScreen(
    item: GuideItem,
    progressEntry: ProgressEntry?,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit,
    onJumpToMap: () -> Unit,
    onSaveNotes: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val isCompleted = progressEntry?.completed == true
    val accent = item.category.accentColor()
    var notesDraft by remember(item.id, progressEntry?.notes) {
        mutableStateOf(progressEntry?.notes ?: "")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ViceObsidian)
            .statusBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top Navigation Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 720.dp)
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("detail_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Voltar",
                    tint = TextPrimary
                )
            }
            Text(
                text = "${item.numberCode} • ${item.category.labelPt.uppercase()}",
                style = MaterialTheme.typography.labelMedium,
                color = accent
            )
            IconButton(
                onClick = onJumpToMap,
                modifier = Modifier.testTag("detail_jump_map_icon")
            ) {
                Icon(
                    imageVector = Icons.Filled.Map,
                    contentDescription = "Ver no mapa",
                    tint = NeonCyan
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Hero Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    color = ViceSurfaceElevated,
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.55f))
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(accent.copy(alpha = 0.18f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = item.category.icon(),
                                    contentDescription = null,
                                    tint = accent,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                text = item.subtitle,
                                style = MaterialTheme.typography.labelLarge,
                                color = accent,
                                modifier = Modifier.weight(1f)
                            )
                            if (item.rarityLabel != null) {
                                RarityPill(label = item.rarityLabel)
                            }
                        }

                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.displayMedium,
                            color = TextPrimary
                        )

                        Text(
                            text = item.summary,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextSecondary
                        )

                        // Metadata Row (District, Coordinates, Difficulty/Condition)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = ViceSurfaceHighest
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.LocationOn,
                                        contentDescription = null,
                                        tint = NeonCyan,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = "${item.district.displayName} (${
                                            String.format(Locale.US, "%.2f", item.mapX)
                                        }, ${String.format(Locale.US, "%.2f", item.mapY)})",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextPrimary
                                    )
                                }
                            }

                            if (item.category == GuideCategory.MISSION) {
                                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                    repeat(5) { idx ->
                                        Icon(
                                            imageVector = Icons.Filled.Star,
                                            contentDescription = null,
                                            tint = if (idx < item.difficulty) SunsetGold else ViceOutline,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                            }
                        }

                        if (item.triggerCondition != null) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = NeonCyan.copy(alpha = 0.12f),
                                border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.4f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Schedule,
                                        contentDescription = null,
                                        tint = NeonCyan,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "Condição: ${item.triggerCondition}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = NeonCyan
                                    )
                                }
                            }
                        }

                        // Reward callout
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MintSuccess.copy(alpha = 0.12f),
                            border = BorderStroke(1.dp, MintSuccess.copy(alpha = 0.35f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.EmojiEvents,
                                    contentDescription = null,
                                    tint = MintSuccess,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "Recompensa: ${item.reward}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MintSuccess
                                )
                            }
                        }

                        // Action Buttons: Complete & Jump to Map
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = onToggleCompleted,
                                shape = MaterialTheme.shapes.small,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isCompleted) MintSuccess else NeonMagenta,
                                    contentColor = if (isCompleted) ViceObsidian else TextPrimary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("detail_toggle_complete_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (isCompleted) "Concluído" else "Marcar Concluído")
                            }

                            OutlinedButton(
                                onClick = onJumpToMap,
                                shape = MaterialTheme.shapes.small,
                                border = BorderStroke(1.dp, NeonCyan),
                                modifier = Modifier
                                    .height(50.dp)
                                    .testTag("detail_open_map_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Map,
                                    contentDescription = null,
                                    tint = NeonCyan,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Mapa", color = NeonCyan)
                            }
                        }
                    }
                }
            }

            // Weapon Stats (if rare weapon)
            item.weaponStats?.let { stats ->
                item {
                    WeaponStatsBlock(stats = stats)
                }
            }

            // Step-by-step Walkthrough
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = ViceSurfaceElevated,
                    border = BorderStroke(1.dp, ViceOutline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "GUIA PASSO-A-PASSO",
                            style = MaterialTheme.typography.headlineMedium,
                            color = TextPrimary
                        )
                        item.steps.forEachIndexed { index, step ->
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .background(accent.copy(alpha = 0.2f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${index + 1}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = accent
                                    )
                                }
                                Text(
                                    text = step,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = TextPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // Gold Medal Objectives (Missions)
            if (item.goldObjectives.isNotEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        color = ViceSurfaceElevated,
                        border = BorderStroke(1.dp, SunsetGold.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.EmojiEvents,
                                    contentDescription = null,
                                    tint = SunsetGold
                                )
                                Text(
                                    text = "OBJETIVOS MEDALHA DE OURO",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = SunsetGold
                                )
                            }
                            item.goldObjectives.forEach { goal ->
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Star,
                                        contentDescription = null,
                                        tint = SunsetGold,
                                        modifier = Modifier
                                            .padding(top = 3.dp)
                                            .size(14.dp)
                                    )
                                    Text(
                                        text = goal,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = TextPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Pro Tip Callout
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = NeonCyan.copy(alpha = 0.1f),
                    border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Lightbulb,
                            contentDescription = null,
                            tint = NeonCyan,
                            modifier = Modifier.size(22.dp)
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "DICA TÁTICA PRO",
                                style = MaterialTheme.typography.labelMedium,
                                color = NeonCyan
                            )
                            Text(
                                text = item.proTip,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary
                            )
                        }
                    }
                }
            }

            // Personal Synced Notes Editor
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = ViceSurfaceElevated,
                    border = BorderStroke(1.dp, ViceOutline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "AS TUAS NOTAS TÁTICAS",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextSecondary
                        )
                        OutlinedTextField(
                            value = notesDraft,
                            onValueChange = { if (it.length <= 500) notesDraft = it },
                            placeholder = {
                                Text(
                                    "Anota veículos, atalhos ou estratégias pessoais...",
                                    color = TextMuted
                                )
                            },
                            minLines = 3,
                            maxLines = 5,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = NeonMagenta,
                                unfocusedBorderColor = ViceOutline
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("detail_notes_input")
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${notesDraft.length}/500",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted
                            )
                            Button(
                                onClick = { onSaveNotes(notesDraft) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = ViceSurfaceHighest,
                                    contentColor = NeonCyan
                                ),
                                border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.5f)),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("detail_save_notes_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Save,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Guardar Nota")
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
