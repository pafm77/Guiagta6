package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocationAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CustomPin
import com.example.data.GuideCatalog
import com.example.data.GuideCategory
import com.example.data.GuideItem
import com.example.data.LeonidaDistrict
import com.example.data.PinCategory
import com.example.data.ProgressEntry
import com.example.ui.components.LiveSyncBadge
import com.example.ui.components.accentColor
import com.example.ui.components.icon
import com.example.ui.theme.CategoryCustomPinColor
import com.example.ui.theme.CrimsonAlert
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.ViceObsidian
import com.example.ui.theme.ViceOutline
import com.example.ui.theme.ViceSurface
import com.example.ui.theme.ViceSurfaceElevated
import com.example.ui.theme.ViceSurfaceHighest
import com.example.viewmodel.TrackerOverview
import java.util.Locale
import kotlin.math.roundToInt

private enum class MapFilter(val labelPt: String) {
    ALL("Todos"),
    MISSION("Missões"),
    EASTER_EGG("Segredos"),
    WEAPON("Armas"),
    CARD("Cartas"),
    ACTIVITY("100%"),
    CUSTOM("Meus Pins")
}

@Composable
fun InteractiveMapScreen(
    progressMap: Map<String, ProgressEntry>,
    customPins: List<CustomPin>,
    overview: TrackerOverview,
    isSynced: Boolean,
    focusedItemId: String?,
    onClearFocusedItem: () -> Unit,
    onToggleItemCompleted: (GuideItem) -> Unit,
    onOpenGuideDetail: (String) -> Unit,
    onCreateCustomPin: (title: String, description: String, category: PinCategory, mapX: Float, mapY: Float) -> Unit,
    onToggleCustomPinFound: (CustomPin) -> Unit,
    onDeleteCustomPin: (CustomPin) -> Unit
) {
    var activeFilter by remember { mutableStateOf(MapFilter.ALL) }
    var hideCompleted by remember { mutableStateOf(false) }
    var isPlacingCustomPin by remember { mutableStateOf(false) }
    var pendingPinCoords by remember { mutableStateOf<Pair<Float, Float>?>(null) }

    var selectedCatalogItem by remember { mutableStateOf<GuideItem?>(null) }
    var selectedCustomPin by remember { mutableStateOf<CustomPin?>(null) }

    var scale by remember { mutableFloatStateOf(1.25f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    val filteredCatalogItems = remember(activeFilter, hideCompleted, progressMap) {
        if (activeFilter == MapFilter.CUSTOM) {
            emptyList()
        } else {
            GuideCatalog.allItems.filter { item ->
                val matchesCategory = when (activeFilter) {
                    MapFilter.ALL -> true
                    MapFilter.MISSION -> item.category == GuideCategory.MISSION
                    MapFilter.EASTER_EGG -> item.category == GuideCategory.EASTER_EGG
                    MapFilter.WEAPON -> item.category == GuideCategory.WEAPON
                    MapFilter.CARD -> item.category == GuideCategory.CARD
                    MapFilter.ACTIVITY -> item.category == GuideCategory.ACTIVITY
                    MapFilter.CUSTOM -> false
                }
                val isDone = progressMap[item.id]?.completed == true
                matchesCategory && (!hideCompleted || !isDone)
            }
        }
    }

    val filteredCustomPins = remember(activeFilter, hideCompleted, customPins) {
        if (activeFilter == MapFilter.ALL || activeFilter == MapFilter.CUSTOM) {
            customPins.filter { !hideCompleted || !it.found }
        } else {
            emptyList()
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF070C18))
    ) {
        val density = LocalDensity.current
        val viewportWidthPx = with(density) { maxWidth.toPx() }
        val viewportHeightPx = with(density) { maxHeight.toPx() }
        val mapSideDp = maxOf(maxWidth, maxHeight)
        val mapSidePx = with(density) { mapSideDp.toPx() }

        // Handle deep-link focus from GuideDetailScreen
        LaunchedEffect(focusedItemId, mapSidePx) {
            if (focusedItemId != null) {
                val target = GuideCatalog.byId[focusedItemId]
                if (target != null) {
                    activeFilter = MapFilter.ALL
                    hideCompleted = false
                    selectedCustomPin = null
                    selectedCatalogItem = target
                    scale = 2.0f
                    val dx = (0.5f - target.mapX) * mapSidePx * scale
                    val dy = (0.5f - target.mapY) * mapSidePx * scale
                    val maxPanX = (mapSidePx * scale) * 0.45f
                    val maxPanY = (mapSidePx * scale) * 0.45f
                    offset = Offset(
                        x = dx.coerceIn(-maxPanX, maxPanX),
                        y = dy.coerceIn(-maxPanY, maxPanY)
                    )
                }
                onClearFocusedItem()
            }
        }

        // Interactive Pannable & Zoomable Map Canvas
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        val newScale = (scale * zoom).coerceIn(1.0f, 3.4f)
                        scale = newScale
                        val maxPanX = (mapSidePx * newScale) * 0.48f
                        val maxPanY = (mapSidePx * newScale) * 0.48f
                        offset = Offset(
                            x = (offset.x + pan.x).coerceIn(-maxPanX, maxPanX),
                            y = (offset.y + pan.y).coerceIn(-maxPanY, maxPanY)
                        )
                    }
                }
                .pointerInput(isPlacingCustomPin, scale, offset, mapSidePx, viewportWidthPx, viewportHeightPx) {
                    detectTapGestures { tapOffset ->
                        if (isPlacingCustomPin) {
                            val centerX = viewportWidthPx / 2f
                            val centerY = viewportHeightPx / 2f
                            val localX = (tapOffset.x - centerX - offset.x) / scale + (mapSidePx / 2f)
                            val localY = (tapOffset.y - centerY - offset.y) / scale + (mapSidePx / 2f)
                            val normX = (localX / mapSidePx).coerceIn(0.05f, 0.95f)
                            val normY = (localY / mapSidePx).coerceIn(0.05f, 0.95f)
                            pendingPinCoords = normX to normY
                            isPlacingCustomPin = false
                        } else {
                            selectedCatalogItem = null
                            selectedCustomPin = null
                        }
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(mapSideDp)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        translationX = offset.x
                        translationY = offset.y
                    }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_leonida_map_1796165993286),
                    contentDescription = "Mapa interativo de Leonida e Vice City",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // District Labels
                LeonidaDistrict.entries.forEach { district ->
                    val pxX = (district.labelX * mapSidePx).roundToInt()
                    val pxY = (district.labelY * mapSidePx).roundToInt()
                    Box(
                        modifier = Modifier
                            .offset { IntOffset(pxX - 58, pxY - 12) }
                            .graphicsLayer {
                                val inv = (1f / scale).coerceIn(0.45f, 1f)
                                scaleX = inv
                                scaleY = inv
                            }
                            .background(
                                ViceObsidian.copy(alpha = 0.62f),
                                RoundedCornerShape(4.dp)
                            )
                            .border(
                                0.5.dp,
                                NeonCyan.copy(alpha = 0.35f),
                                RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = district.displayName.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextPrimary.copy(alpha = 0.85f)
                        )
                    }
                }

                // Catalog Map Pins
                filteredCatalogItems.forEach { item ->
                    val isCompleted = progressMap[item.id]?.completed == true
                    val isSelected = selectedCatalogItem?.id == item.id
                    val accent = if (isCompleted) MintSuccess else item.category.accentColor()
                    val pxX = (item.mapX * mapSidePx).roundToInt()
                    val pxY = (item.mapY * mapSidePx).roundToInt()

                    Box(
                        modifier = Modifier
                            .offset { IntOffset(pxX - 18, pxY - 18) }
                            .graphicsLayer {
                                val inv = (1f / scale).coerceIn(0.42f, 1.0f)
                                val bump = if (isSelected) 1.28f else 1.0f
                                scaleX = inv * bump
                                scaleY = inv * bump
                            }
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(
                                if (isSelected) accent else ViceObsidian.copy(alpha = 0.88f)
                            )
                            .border(
                                width = if (isSelected) 2.5.dp else 1.5.dp,
                                color = if (isSelected) TextPrimary else accent,
                                shape = CircleShape
                            )
                            .testTag("map_pin_${item.id}")
                            .clickable {
                                selectedCustomPin = null
                                selectedCatalogItem = item
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isCompleted) Icons.Filled.Check else item.category.icon(),
                            contentDescription = item.title,
                            tint = if (isSelected) ViceObsidian else accent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Custom User Map Pins
                filteredCustomPins.forEach { pin ->
                    val pinCat = PinCategory.fromRaw(pin.category)
                    val isSelected = selectedCustomPin?.id == pin.id
                    val accent = if (pin.found) MintSuccess else pinCat.accentColor()
                    val pxX = (pin.mapX.toFloat() * mapSidePx).roundToInt()
                    val pxY = (pin.mapY.toFloat() * mapSidePx).roundToInt()

                    Box(
                        modifier = Modifier
                            .offset { IntOffset(pxX - 18, pxY - 18) }
                            .graphicsLayer {
                                val inv = (1f / scale).coerceIn(0.42f, 1.0f)
                                val bump = if (isSelected) 1.28f else 1.0f
                                scaleX = inv * bump
                                scaleY = inv * bump
                            }
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isSelected) accent else ViceSurfaceElevated)
                            .border(
                                width = 2.dp,
                                color = if (isSelected) TextPrimary else accent,
                                shape = RoundedCornerShape(10.dp)
                            )
                            .testTag("custom_pin_${pin.id}")
                            .clickable {
                                selectedCatalogItem = null
                                selectedCustomPin = pin
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (pin.found) Icons.Filled.Check else pinCat.icon(),
                            contentDescription = pin.title,
                            tint = if (isSelected) ViceObsidian else accent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        // Top Floating Tactical HUD & Filter Chips
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(top = 10.dp)
                .align(Alignment.TopCenter),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                shape = MaterialTheme.shapes.medium,
                color = ViceObsidian.copy(alpha = 0.88f),
                border = BorderStroke(1.dp, ViceOutline)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "MAPA DE LEONIDA",
                            style = MaterialTheme.typography.headlineMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "${overview.completedTotal}/${overview.catalogTotal} CONCLUÍDOS • ${
                                String.format(Locale.US, "%.1f%%", overview.overallPercentage)
                            }",
                            style = MaterialTheme.typography.labelMedium,
                            color = NeonCyan
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        LiveSyncBadge(isSynced = isSynced)
                        IconButton(
                            onClick = { hideCompleted = !hideCompleted },
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(
                                    if (hideCompleted) NeonMagenta.copy(alpha = 0.25f) else ViceSurfaceHighest
                                )
                                .testTag("toggle_hide_completed")
                        ) {
                            Icon(
                                imageVector = if (hideCompleted) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                contentDescription = if (hideCompleted) "Mostrar concluídos" else "Ocultar concluídos",
                                tint = if (hideCompleted) NeonMagenta else TextSecondary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // Category Filter Chips Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MapFilter.entries.forEach { filter ->
                    val selected = activeFilter == filter
                    FilterChip(
                        selected = selected,
                        onClick = { activeFilter = filter },
                        label = {
                            Text(
                                text = filter.labelPt,
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = ViceObsidian.copy(alpha = 0.85f),
                            labelColor = TextSecondary,
                            selectedContainerColor = NeonMagenta,
                            selectedLabelColor = TextPrimary
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = ViceOutline,
                            selectedBorderColor = NeonMagenta
                        ),
                        modifier = Modifier.testTag("map_filter_${filter.name.lowercase()}")
                    )
                }
            }

            // Banner when in "Place Custom Pin" mode
            AnimatedVisibility(visible = isPlacingCustomPin) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp),
                    shape = MaterialTheme.shapes.small,
                    color = CategoryCustomPinColor.copy(alpha = 0.95f)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AddLocationAlt,
                                contentDescription = null,
                                tint = ViceObsidian
                            )
                            Text(
                                text = "Toca em qualquer ponto do mapa para colocar o teu marcador.",
                                style = MaterialTheme.typography.labelLarge,
                                color = ViceObsidian
                            )
                        }
                        IconButton(onClick = { isPlacingCustomPin = false }) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Cancelar modo marcador",
                                tint = ViceObsidian
                            )
                        }
                    }
                }
            }
        }

        // Right-side Map Zoom & Add Pin Controls
        Column(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SmallFloatingActionButton(
                onClick = { scale = (scale + 0.45f).coerceAtMost(3.4f) },
                containerColor = ViceObsidian.copy(alpha = 0.9f),
                contentColor = TextPrimary,
                modifier = Modifier.testTag("map_zoom_in")
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Aproximar mapa")
            }
            SmallFloatingActionButton(
                onClick = {
                    scale = (scale - 0.45f).coerceAtLeast(1.0f)
                    if (scale <= 1.05f) offset = Offset.Zero
                },
                containerColor = ViceObsidian.copy(alpha = 0.9f),
                contentColor = TextPrimary,
                modifier = Modifier.testTag("map_zoom_out")
            ) {
                Icon(Icons.Filled.Remove, contentDescription = "Afastar mapa")
            }
            SmallFloatingActionButton(
                onClick = {
                    scale = 1.25f
                    offset = Offset.Zero
                },
                containerColor = ViceObsidian.copy(alpha = 0.9f),
                contentColor = NeonCyan,
                modifier = Modifier.testTag("map_reset_view")
            ) {
                Icon(Icons.Filled.MyLocation, contentDescription = "Centrar mapa")
            }
            Spacer(modifier = Modifier.height(6.dp))
            FloatingActionButton(
                onClick = {
                    selectedCatalogItem = null
                    selectedCustomPin = null
                    isPlacingCustomPin = !isPlacingCustomPin
                },
                containerColor = if (isPlacingCustomPin) CategoryCustomPinColor else NeonMagenta,
                contentColor = if (isPlacingCustomPin) ViceObsidian else TextPrimary,
                modifier = Modifier.testTag("add_custom_pin_fab")
            ) {
                Icon(Icons.Filled.AddLocationAlt, contentDescription = "Adicionar marcador personalizado")
            }
        }

        // Bottom Pin Preview Card for Catalog Item
        AnimatedVisibility(
            visible = selectedCatalogItem != null,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(14.dp)
        ) {
            selectedCatalogItem?.let { item ->
                val isCompleted = progressMap[item.id]?.completed == true
                CatalogPinPreviewSheet(
                    item = item,
                    completed = isCompleted,
                    onToggleCompleted = { onToggleItemCompleted(item) },
                    onOpenDetail = { onOpenGuideDetail(item.id) },
                    onDismiss = { selectedCatalogItem = null }
                )
            }
        }

        // Bottom Pin Preview Card for Custom User Pin
        AnimatedVisibility(
            visible = selectedCustomPin != null,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(14.dp)
        ) {
            selectedCustomPin?.let { pin ->
                // Read freshest version from live list
                val livePin = customPins.firstOrNull { it.id == pin.id } ?: pin
                CustomPinPreviewSheet(
                    pin = livePin,
                    onToggleFound = { onToggleCustomPinFound(livePin) },
                    onDelete = {
                        onDeleteCustomPin(livePin)
                        selectedCustomPin = null
                    },
                    onDismiss = { selectedCustomPin = null }
                )
            }
        }
    }

    // Add Custom Pin Dialog
    pendingPinCoords?.let { (x, y) ->
        AddCustomPinDialog(
            mapX = x,
            mapY = y,
            onDismiss = { pendingPinCoords = null },
            onSave = { title, desc, cat ->
                onCreateCustomPin(title, desc, cat, x, y)
                pendingPinCoords = null
            }
        )
    }
}

@Composable
private fun CatalogPinPreviewSheet(
    item: GuideItem,
    completed: Boolean,
    onToggleCompleted: () -> Unit,
    onOpenDetail: () -> Unit,
    onDismiss: () -> Unit
) {
    val accent = item.category.accentColor()
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("map_pin_preview_sheet"),
        shape = MaterialTheme.shapes.large,
        color = ViceSurface.copy(alpha = 0.96f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.65f)),
        tonalElevation = 8.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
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
                    Column {
                        Text(
                            text = "${item.numberCode} • ${item.district.displayName.uppercase()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = accent
                        )
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Fechar", tint = TextSecondary)
                }
            }

            Text(
                text = item.summary,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onToggleCompleted,
                    shape = MaterialTheme.shapes.small,
                    border = BorderStroke(1.dp, if (completed) MintSuccess else ViceOutline),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("map_preview_toggle_complete")
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = if (completed) MintSuccess else TextSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (completed) "Concluído" else "Concluir",
                        color = if (completed) MintSuccess else TextPrimary
                    )
                }
                Button(
                    onClick = onOpenDetail,
                    shape = MaterialTheme.shapes.small,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonMagenta,
                        contentColor = TextPrimary
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("map_preview_open_guide")
                ) {
                    Icon(
                        imageVector = Icons.Filled.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Ver Guia")
                }
            }
        }
    }
}

@Composable
private fun CustomPinPreviewSheet(
    pin: CustomPin,
    onToggleFound: () -> Unit,
    onDelete: () -> Unit,
    onDismiss: () -> Unit
) {
    val pinCat = PinCategory.fromRaw(pin.category)
    val accent = pinCat.accentColor()
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = ViceSurface.copy(alpha = 0.96f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.7f)),
        tonalElevation = 8.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Place,
                        contentDescription = null,
                        tint = accent
                    )
                    Column {
                        Text(
                            text = "MEU MARCADOR • ${pinCat.labelPt.uppercase()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = accent
                        )
                        Text(
                            text = pin.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Fechar", tint = TextSecondary)
                }
            }

            if (pin.description.isNotBlank()) {
                Text(
                    text = pin.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }

            Text(
                text = "COORD: X ${String.format(Locale.US, "%.2f", pin.mapX)} • Y ${String.format(Locale.US, "%.2f", pin.mapY)}",
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onToggleFound,
                    shape = MaterialTheme.shapes.small,
                    border = BorderStroke(1.dp, if (pin.found) MintSuccess else ViceOutline),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = if (pin.found) MintSuccess else TextSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (pin.found) "Encontrado" else "Marcar",
                        color = if (pin.found) MintSuccess else TextPrimary
                    )
                }
                OutlinedButton(
                    onClick = onDelete,
                    shape = MaterialTheme.shapes.small,
                    border = BorderStroke(1.dp, CrimsonAlert.copy(alpha = 0.65f)),
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "Apagar marcador",
                        tint = CrimsonAlert,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun AddCustomPinDialog(
    mapX: Float,
    mapY: Float,
    onDismiss: () -> Unit,
    onSave: (String, String, PinCategory) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(PinCategory.CUSTOM) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = ViceSurface,
        title = {
            Text(
                text = "NOVO MARCADOR NO MAPA",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Posição: X ${String.format(Locale.US, "%.2f", mapX)} • Y ${String.format(Locale.US, "%.2f", mapY)}",
                    style = MaterialTheme.typography.labelMedium,
                    color = NeonCyan
                )
                OutlinedTextField(
                    value = title,
                    onValueChange = { if (it.length <= 80) title = it },
                    label = { Text("Nome do local") },
                    placeholder = { Text("Ex: Spawn carro raro") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("custom_pin_title_input")
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { if (it.length <= 300) description = it },
                    label = { Text("Notas (opcional)") },
                    placeholder = { Text("Dica ou horário de aparição") },
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PinCategory.entries.forEach { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat.labelPt, style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(title.trim(), description.trim(), selectedCategory) },
                enabled = title.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = NeonMagenta),
                modifier = Modifier.testTag("confirm_custom_pin_button")
            ) {
                Text("Guardar Pin")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar", color = TextSecondary)
            }
        }
    )
}
