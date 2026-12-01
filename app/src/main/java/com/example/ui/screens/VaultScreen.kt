package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.data.LeonidaDistrict
import com.example.data.ProgressEntry
import com.example.ui.components.GuideItemCard
import com.example.ui.components.LiveSyncBadge
import com.example.ui.components.accentColor
import com.example.ui.components.icon
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.ViceObsidian
import com.example.ui.theme.ViceOutline
import com.example.ui.theme.ViceSurfaceElevated

private val VaultCategories = listOf(
    GuideCategory.EASTER_EGG,
    GuideCategory.WEAPON,
    GuideCategory.CARD,
    GuideCategory.ACTIVITY
)

@Composable
fun VaultScreen(
    progressMap: Map<String, ProgressEntry>,
    isSynced: Boolean,
    onOpenDetail: (String) -> Unit,
    onToggleCompleted: (GuideItem) -> Unit
) {
    var selectedCategory by remember { mutableStateOf(GuideCategory.EASTER_EGG) }
    var selectedDistrict by remember { mutableStateOf<LeonidaDistrict?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val itemsInCategory = remember(selectedCategory) {
        GuideCatalog.itemsForCategory(selectedCategory)
    }

    val filteredItems = remember(itemsInCategory, selectedDistrict, searchQuery) {
        val q = searchQuery.trim().lowercase()
        itemsInCategory.filter { item ->
            val matchesDistrict = selectedDistrict == null || item.district == selectedDistrict
            val matchesQuery = q.isEmpty() ||
                item.title.lowercase().contains(q) ||
                item.summary.lowercase().contains(q) ||
                item.district.displayName.lowercase().contains(q)
            matchesDistrict && matchesQuery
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
                            text = "SEGREDOS & ARSENAL",
                            style = MaterialTheme.typography.displayMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "Easter Eggs, Armas Raras, Cartas e Desafios 100%",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    LiveSyncBadge(isSynced = isSynced)
                }
            }

            // 4-way Category Selector Tiles with live progress counters
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    VaultCategories.forEach { category ->
                        val catItems = GuideCatalog.itemsForCategory(category)
                        val done = catItems.count { progressMap[it.id]?.completed == true }
                        val isSelected = selectedCategory == category
                        val accent = category.accentColor()

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(MaterialTheme.shapes.medium)
                                .clickable { selectedCategory = category }
                                .testTag("vault_cat_${category.name.lowercase()}"),
                            shape = MaterialTheme.shapes.medium,
                            color = if (isSelected) accent.copy(alpha = 0.2f) else ViceSurfaceElevated,
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) accent else ViceOutline
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = category.icon(),
                                    contentDescription = category.labelPt,
                                    tint = if (isSelected) accent else TextSecondary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = category.shortLabelPt,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isSelected) TextPrimary else TextSecondary,
                                    maxLines = 1
                                )
                                Text(
                                    text = "$done/${catItems.size}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent
                                )
                            }
                        }
                    }
                }
            }

            // Search + District Filter Row
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Procurar em ${selectedCategory.labelPt}...", color = TextMuted) },
                        leadingIcon = {
                            Icon(Icons.Filled.Search, contentDescription = null, tint = TextSecondary)
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Filled.Close, contentDescription = "Limpar", tint = TextSecondary)
                                }
                            }
                        },
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = selectedCategory.accentColor(),
                            unfocusedBorderColor = ViceOutline,
                            focusedContainerColor = ViceSurfaceElevated,
                            unfocusedContainerColor = ViceSurfaceElevated
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("vault_search_input")
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedDistrict == null,
                            onClick = { selectedDistrict = null },
                            label = { Text("Toda Leonida") },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = ViceSurfaceElevated,
                                labelColor = TextSecondary,
                                selectedContainerColor = NeonCyan,
                                selectedLabelColor = ViceObsidian
                            )
                        )
                        LeonidaDistrict.entries.forEach { district ->
                            val isSelected = selectedDistrict == district
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    selectedDistrict = if (isSelected) null else district
                                },
                                label = { Text(district.displayName) },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = ViceSurfaceElevated,
                                    labelColor = TextSecondary,
                                    selectedContainerColor = NeonCyan,
                                    selectedLabelColor = ViceObsidian
                                )
                            )
                        }
                    }
                }
            }

            if (filteredItems.isEmpty()) {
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
                                text = "Sem resultados nesta zona",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "Experimenta selecionar 'Toda Leonida' para ver todos os itens.",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }
                }
            } else {
                items(filteredItems, key = { it.id }) { item ->
                    val entry = progressMap[item.id]
                    GuideItemCard(
                        item = item,
                        completed = entry?.completed == true,
                        hasNotes = !entry?.notes.isNullOrBlank(),
                        onCardClick = { onOpenDetail(item.id) },
                        onToggleCompleted = { onToggleCompleted(item) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
