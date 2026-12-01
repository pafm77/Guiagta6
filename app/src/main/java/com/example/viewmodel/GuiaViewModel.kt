package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CustomPin
import com.example.data.GuideCatalog
import com.example.data.GuideCategory
import com.example.data.GuideItem
import com.example.data.LeonidaDistrict
import com.example.data.PinCategory
import com.example.data.ProgressEntry
import com.example.data.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface PlayerSessionState {
    data object Loading : PlayerSessionState
    data object NeedsName : PlayerSessionState
    data class Active(val playerName: String) : PlayerSessionState
}

data class CategoryProgress(
    val category: GuideCategory,
    val completed: Int,
    val total: Int
) {
    val fraction: Float get() = if (total == 0) 0f else completed.toFloat() / total.toFloat()
    val percentage: Int get() = (fraction * 100f).toInt()
}

data class DistrictProgress(
    val district: LeonidaDistrict,
    val completed: Int,
    val total: Int
) {
    val fraction: Float get() = if (total == 0) 0f else completed.toFloat() / total.toFloat()
}

data class TrackerOverview(
    val completedTotal: Int,
    val catalogTotal: Int,
    val overallFraction: Float,
    val overallPercentage: Float,
    val byCategory: List<CategoryProgress>,
    val byDistrict: List<DistrictProgress>,
    val customPinsCount: Int,
    val customPinsFound: Int,
    val nextRecommendedItem: GuideItem?
)

enum class AppTab(val labelPt: String) {
    MAP("Mapa"),
    MISSIONS("Missões"),
    VAULT("Segredos"),
    TRACKER("Progresso")
}

class GuiaViewModel(
    private val repository: ProgressRepository
) : ViewModel() {

    val playerSession: StateFlow<PlayerSessionState> =
        repository.observePlayerName()
            .map { name ->
                if (name.isNullOrBlank()) PlayerSessionState.NeedsName
                else PlayerSessionState.Active(name)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = PlayerSessionState.Loading
            )

    val progressMap: StateFlow<Map<String, ProgressEntry>> =
        repository.observeProgress()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = emptyMap()
            )

    val customPins: StateFlow<List<CustomPin>> =
        repository.observeCustomPins()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = emptyList()
            )

    val trackerOverview: StateFlow<TrackerOverview> = combine(
        progressMap,
        customPins
    ) { progress, pins ->
        val allItems = GuideCatalog.allItems
        val completedIds = progress.values
            .filter { it.completed }
            .map { it.itemId }
            .toSet()

        val completedTotal = allItems.count { it.id in completedIds }
        val catalogTotal = allItems.size
        val overallFraction = if (catalogTotal == 0) 0f else completedTotal.toFloat() / catalogTotal.toFloat()

        val byCategory = GuideCategory.entries.map { cat ->
            val items = allItems.filter { it.category == cat }
            CategoryProgress(
                category = cat,
                completed = items.count { it.id in completedIds },
                total = items.size
            )
        }

        val byDistrict = LeonidaDistrict.entries.map { dist ->
            val items = allItems.filter { it.district == dist }
            DistrictProgress(
                district = dist,
                completed = items.count { it.id in completedIds },
                total = items.size
            )
        }

        val nextRecommended = allItems.firstOrNull { it.id !in completedIds }

        TrackerOverview(
            completedTotal = completedTotal,
            catalogTotal = catalogTotal,
            overallFraction = overallFraction,
            overallPercentage = overallFraction * 100f,
            byCategory = byCategory,
            byDistrict = byDistrict,
            customPinsCount = pins.size,
            customPinsFound = pins.count { it.found },
            nextRecommendedItem = nextRecommended
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = TrackerOverview(
            completedTotal = 0,
            catalogTotal = GuideCatalog.allItems.size,
            overallFraction = 0f,
            overallPercentage = 0f,
            byCategory = GuideCategory.entries.map { cat ->
                CategoryProgress(cat, 0, GuideCatalog.itemsForCategory(cat).size)
            },
            byDistrict = LeonidaDistrict.entries.map { dist ->
                DistrictProgress(dist, 0, GuideCatalog.allItems.count { it.district == dist })
            },
            customPinsCount = 0,
            customPinsFound = 0,
            nextRecommendedItem = GuideCatalog.allItems.firstOrNull()
        )
    )

    private val _selectedTab = MutableStateFlow(AppTab.MAP)
    val selectedTab: StateFlow<AppTab> = _selectedTab.asStateFlow()

    private val _selectedDetailItemId = MutableStateFlow<String?>(null)
    val selectedDetailItemId: StateFlow<String?> = _selectedDetailItemId.asStateFlow()

    private val _focusedMapItemId = MutableStateFlow<String?>(null)
    val focusedMapItemId: StateFlow<String?> = _focusedMapItemId.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    fun setPlayerName(name: String) {
        viewModelScope.launch {
            val result = repository.savePlayerName(name)
            if (result.isSuccess) {
                _snackbarMessage.value = "Bem-vindo a Leonida, ${name.trim()}!"
            } else {
                _snackbarMessage.value = "Escolhe um nome válido para continuar."
            }
        }
    }

    fun selectTab(tab: AppTab) {
        _selectedTab.value = tab
    }

    fun openDetail(itemId: String) {
        _selectedDetailItemId.value = itemId
    }

    fun closeDetail() {
        _selectedDetailItemId.value = null
    }

    fun jumpToMapPin(itemId: String) {
        _selectedDetailItemId.value = null
        _focusedMapItemId.value = itemId
        _selectedTab.value = AppTab.MAP
    }

    fun clearFocusedMapPin() {
        _focusedMapItemId.value = null
    }

    fun consumeSnackbar() {
        _snackbarMessage.value = null
    }

    fun toggleItemCompleted(item: GuideItem) {
        val existing = progressMap.value[item.id]
        val nextCompleted = !(existing?.completed ?: false)

        viewModelScope.launch {
            val result = repository.setItemCompleted(
                item = item,
                completed = nextCompleted,
                existingEntry = existing
            )
            _snackbarMessage.value = if (result.isSuccess) {
                if (nextCompleted) "Concluído: ${item.title}" else "Desmarcado: ${item.title}"
            } else {
                "Erro ao guardar progresso."
            }
        }
    }

    fun savePersonalNotes(item: GuideItem, notes: String) {
        val existing = progressMap.value[item.id]
        viewModelScope.launch {
            val result = repository.saveItemNotes(
                item = item,
                notes = notes,
                existingEntry = existing
            )
            _snackbarMessage.value = if (result.isSuccess) {
                "Nota tática guardada."
            } else {
                "Não foi possível guardar a nota."
            }
        }
    }

    fun createCustomPin(
        title: String,
        description: String,
        category: PinCategory,
        mapX: Float,
        mapY: Float
    ) {
        viewModelScope.launch {
            val result = repository.addCustomPin(
                title = title,
                description = description,
                category = category,
                mapX = mapX,
                mapY = mapY
            )
            _snackbarMessage.value = if (result.isSuccess) {
                "Marcador '$title' adicionado ao mapa."
            } else {
                "Erro ao criar marcador personalizado."
            }
        }
    }

    fun toggleCustomPinFound(pin: CustomPin) {
        viewModelScope.launch {
            val result = repository.toggleCustomPinFound(
                pinId = pin.id,
                found = !pin.found
            )
            if (result.isFailure) {
                _snackbarMessage.value = "Erro ao atualizar marcador."
            }
        }
    }

    fun deleteCustomPin(pin: CustomPin) {
        viewModelScope.launch {
            val result = repository.deleteCustomPin(pinId = pin.id)
            _snackbarMessage.value = if (result.isSuccess) {
                "Marcador removido."
            } else {
                "Erro ao remover marcador."
            }
        }
    }

    private companion object {
        const val STOP_TIMEOUT_MS = 5000L
    }
}
