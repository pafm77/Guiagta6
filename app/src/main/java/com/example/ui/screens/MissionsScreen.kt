package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.GuideCatalog
import com.example.data.GuideCategory
import com.example.data.GuideItem
import com.example.data.ProgressEntry
import com.example.ui.components.GuideItemCard
import com.example.ui.components.LiveSyncBadge
import com.example.ui.theme.CategoryMissionColor
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.ViceObsidian
import com.example.ui.theme.ViceOutline
import com.example.ui.theme.ViceSurfaceElevated
import com.example.ui.theme.ViceSurfaceHighest

private enum class StatusFilter(val labelPt: String) {
    ALL("Todas"),
    PENDING("Pendentes"),
    DONE("Concluídas")
}

@Composable
fun MissionsScreen(
    progressMap: Map<String, ProgressEntry>,
    isSynced: Boolean,
    onOpenDetail: (String) -> Unit,
    onToggleCompleted: (GuideItem) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var statusFilter by remember { mutableStateOf(StatusFilter.ALL) }

    val allMissions = remember { GuideCatalog.itemsForCategory(GuideCategory.MISSION) }
    val completedCount = remember(progressMap) {
        allMissions.count { progressMap[it.id]?.completed == true }
    }
    val fraction = if (allMissions.isEmpty()) 0f else completedCount.toFloat() / allMissions.size.toFloat()

    val filteredMissions = remember(searchQuery, statusFilter, progressMap) {
        val q = searchQuery.trim().lowercase()
        allMissions.filter { item ->
            val isDone = progressMap[item.id]?.completed == true
            val matchesStatus = when (statusFilter) {
                StatusFilter.ALL -> true
                StatusFilter.PENDING -> !isDone
                StatusFilter.DONE -> isDone
            }
            val matchesQuery = q.isEmpty() ||
                item.title.lowercase().contains(q) ||
                item.district.displayName.lowercase().contains(q) ||
                item.subtitle.lowercase().contains(q)
            matchesStatus && matchesQuery
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ViceObsidian)
            .statusBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "MISSÕES PRINCIPAIS",
                            style = MaterialTheme.typography.displayMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "Guias táticos e objetivos de Medalha de Ouro",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    LiveSyncBadge(isSynced = isSynced)
                }
            }

            // Mission Progress Summary Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = ViceSurfaceElevated,
                    border = BorderStroke(1.dp, CategoryMissionColor.copy(alpha = 0.45f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "CAMPANHA DE LEONIDA",
                                style = MaterialTheme.typography.labelMedium,
                                color = CategoryMissionColor
                            )
                            Text(
                                text = "$completedCount / ${allMissions.size} (${(fraction * 100).toInt()}%)",
                                style = MaterialTheme.typography.labelMedium,
                                color = MintSuccess
                            )
                        }
                        LinearProgressIndicator(
                            progress = { fraction },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = NeonMagenta,
                            trackColor = ViceSurfaceHighest
                        )
                    }
                }
            }

            // Search & Filter Bar
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Procurar missão ou distrito...", color = TextMuted) },
                        leadingIcon = {
                            Icon(Icons.Filled.Search, contentDescription = null, tint = TextSecondary)
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Filled.Close, contentDescription = "Limpar pesquisa", tint = TextSecondary)
                                }
                            }
                        },
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NeonMagenta,
                            unfocusedBorderColor = ViceOutline,
                            focusedContainerColor = ViceSurfaceElevated,
                            unfocusedContainerColor = ViceSurfaceElevated
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("missions_search_input")
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StatusFilter.entries.forEach { filter ->
                            val selected = statusFilter == filter
                            FilterChip(
                                selected = selected,
                                onClick = { statusFilter = filter },
                                label = { Text(filter.labelPt) },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = ViceSurfaceElevated,
                                    labelColor = TextSecondary,
                                    selectedContainerColor = NeonMagenta,
                                    selectedLabelColor = TextPrimary
                                ),
                                modifier = Modifier.testTag("missions_filter_${filter.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            if (filteredMissions.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        color = ViceSurfaceElevated,
                        border = BorderStroke(1.dp, ViceOutline)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Nenhuma missão encontrada",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "Ajusta o filtro ou limpa o texto de pesquisa.",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }
                }
            } else {
                items(filteredMissions, key = { it.id }) { mission ->
                    val entry = progressMap[mission.id]
                    GuideItemCard(
                        item = mission,
                        completed = entry?.completed == true,
                        hasNotes = !entry?.notes.isNullOrBlank(),
                        onCardClick = { onOpenDetail(mission.id) },
                        onToggleCompleted = { onToggleCompleted(mission) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
