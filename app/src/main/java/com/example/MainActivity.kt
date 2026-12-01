package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.GuiaDatabase
import com.example.data.GuideCatalog
import com.example.data.ProgressRepository
import com.example.ui.screens.GuideDetailScreen
import com.example.ui.screens.InteractiveMapScreen
import com.example.ui.screens.MissionsScreen
import com.example.ui.screens.PlayerEntryScreen
import com.example.ui.screens.TrackerScreen
import com.example.ui.screens.VaultScreen
import com.example.ui.theme.GuiaGtaViTheme
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonMagentaContainer
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.ViceObsidian
import com.example.ui.theme.ViceSurface
import com.example.viewmodel.AppTab
import com.example.viewmodel.GuiaViewModel
import com.example.viewmodel.PlayerSessionState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            GuiaGtaViTheme {
                GuiaAppRoot()
            }
        }
    }
}

@Composable
fun GuiaAppRoot() {
    val viewModel: GuiaViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY em falta em CreationExtras"
                }
                val db = GuiaDatabase.getInstance(app)
                GuiaViewModel(ProgressRepository(db.guiaDao()))
            }
        }
    )

    val session by viewModel.playerSession.collectAsStateWithLifecycle()

    when (val current = session) {
        PlayerSessionState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(ViceObsidian),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = NeonMagenta)
            }
        }

        PlayerSessionState.NeedsName -> {
            PlayerEntryScreen(
                onEnterWithPlayerName = { chosenName ->
                    viewModel.setPlayerName(chosenName)
                }
            )
        }

        is PlayerSessionState.Active -> {
            MainGuiaShell(
                viewModel = viewModel,
                playerName = current.playerName
            )
        }
    }
}

@Composable
private fun MainGuiaShell(
    viewModel: GuiaViewModel,
    playerName: String
) {
    val progressMap by viewModel.progressMap.collectAsStateWithLifecycle()
    val customPins by viewModel.customPins.collectAsStateWithLifecycle()
    val overview by viewModel.trackerOverview.collectAsStateWithLifecycle()
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val selectedDetailItemId by viewModel.selectedDetailItemId.collectAsStateWithLifecycle()
    val focusedMapItemId by viewModel.focusedMapItemId.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        val msg = snackbarMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.consumeSnackbar()
        }
    }

    val detailItem = selectedDetailItemId?.let { GuideCatalog.byId[it] }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            containerColor = ViceObsidian,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useNavigationRail && detailItem == null) {
                    NavigationBar(
                        containerColor = ViceSurface,
                        tonalElevation = 0.dp
                    ) {
                        AppTab.entries.forEach { tab ->
                            val selected = selectedTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = tabIcon(tab, selected),
                                        contentDescription = tab.labelPt
                                    )
                                },
                                label = { Text(tab.labelPt) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = NeonMagenta,
                                    selectedTextColor = TextPrimary,
                                    indicatorColor = NeonMagentaContainer,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                ),
                                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail && detailItem == null) {
                    NavigationRail(
                        containerColor = ViceSurface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        AppTab.entries.forEach { tab ->
                            val selected = selectedTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = tabIcon(tab, selected),
                                        contentDescription = tab.labelPt
                                    )
                                },
                                label = { Text(tab.labelPt) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = NeonMagenta,
                                    selectedTextColor = TextPrimary,
                                    indicatorColor = NeonMagentaContainer,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                ),
                                modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    if (detailItem != null) {
                        GuideDetailScreen(
                            item = detailItem,
                            progressEntry = progressMap[detailItem.id],
                            onBack = { viewModel.closeDetail() },
                            onToggleCompleted = { viewModel.toggleItemCompleted(detailItem) },
                            onJumpToMap = { viewModel.jumpToMapPin(detailItem.id) },
                            onSaveNotes = { notes -> viewModel.savePersonalNotes(detailItem, notes) }
                        )
                    } else {
                        when (selectedTab) {
                            AppTab.MAP -> InteractiveMapScreen(
                                progressMap = progressMap,
                                customPins = customPins,
                                overview = overview,
                                isSynced = true,
                                focusedItemId = focusedMapItemId,
                                onClearFocusedItem = { viewModel.clearFocusedMapPin() },
                                onToggleItemCompleted = { viewModel.toggleItemCompleted(it) },
                                onOpenGuideDetail = { viewModel.openDetail(it) },
                                onCreateCustomPin = { title, desc, cat, x, y ->
                                    viewModel.createCustomPin(title, desc, cat, x, y)
                                },
                                onToggleCustomPinFound = { viewModel.toggleCustomPinFound(it) },
                                onDeleteCustomPin = { viewModel.deleteCustomPin(it) }
                            )

                            AppTab.MISSIONS -> MissionsScreen(
                                progressMap = progressMap,
                                isSynced = true,
                                onOpenDetail = { viewModel.openDetail(it) },
                                onToggleCompleted = { viewModel.toggleItemCompleted(it) }
                            )

                            AppTab.VAULT -> VaultScreen(
                                progressMap = progressMap,
                                isSynced = true,
                                onOpenDetail = { viewModel.openDetail(it) },
                                onToggleCompleted = { viewModel.toggleItemCompleted(it) }
                            )

                            AppTab.TRACKER -> TrackerScreen(
                                overview = overview,
                                playerName = playerName,
                                isSynced = true,
                                onOpenGuideDetail = { viewModel.openDetail(it) },
                                onRenamePlayer = { newName -> viewModel.setPlayerName(newName) }
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun tabIcon(tab: AppTab, selected: Boolean): ImageVector = when (tab) {
    AppTab.MAP -> if (selected) Icons.Filled.Map else Icons.Outlined.Map
    AppTab.MISSIONS -> if (selected) Icons.Filled.Flag else Icons.Outlined.Flag
    AppTab.VAULT -> if (selected) Icons.Filled.AutoAwesome else Icons.Outlined.AutoAwesome
    AppTab.TRACKER -> if (selected) Icons.Filled.Insights else Icons.Outlined.Insights
}
