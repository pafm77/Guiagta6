package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class ProgressRepository(
    private val dao: GuiaDao
) {
    fun observePlayerName(): Flow<String?> =
        dao.observePlayerProfile().map { it?.playerName?.takeIf(String::isNotBlank) }

    fun observeProgress(): Flow<Map<String, ProgressEntry>> =
        dao.observeAllProgress().map { entities ->
            entities.associate { entity ->
                entity.itemId to ProgressEntry(
                    itemId = entity.itemId,
                    category = entity.category,
                    completed = entity.completed,
                    notes = entity.notes,
                    updatedAtMillis = entity.updatedAtMillis
                )
            }
        }

    fun observeCustomPins(): Flow<List<CustomPin>> =
        dao.observeCustomPins().map { entities ->
            entities.map { entity ->
                CustomPin(
                    id = entity.id,
                    title = entity.title,
                    description = entity.description,
                    category = entity.category,
                    mapX = entity.mapX,
                    mapY = entity.mapY,
                    found = entity.found,
                    createdAtMillis = entity.createdAtMillis
                )
            }
        }

    suspend fun savePlayerName(name: String): Result<Unit> = runCatching {
        val clean = name.trim().take(40)
        require(clean.isNotEmpty()) { "Escolhe um nome no jogo para entrar." }
        dao.upsertPlayerProfile(
            PlayerProfileEntity(
                id = 1,
                playerName = clean,
                updatedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun clearPlayerName(): Result<Unit> = runCatching {
        dao.clearPlayerProfile()
    }

    suspend fun setItemCompleted(
        item: GuideItem,
        completed: Boolean,
        existingEntry: ProgressEntry?
    ): Result<Unit> = runCatching {
        dao.upsertProgress(
            ProgressEntryEntity(
                itemId = item.id,
                category = item.category.name,
                completed = completed,
                notes = existingEntry?.notes ?: "",
                updatedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun saveItemNotes(
        item: GuideItem,
        notes: String,
        existingEntry: ProgressEntry?
    ): Result<Unit> = runCatching {
        val safeNotes = notes.trim().take(500)
        dao.upsertProgress(
            ProgressEntryEntity(
                itemId = item.id,
                category = item.category.name,
                completed = existingEntry?.completed ?: false,
                notes = safeNotes,
                updatedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun addCustomPin(
        title: String,
        description: String,
        category: PinCategory,
        mapX: Float,
        mapY: Float
    ): Result<Unit> = runCatching {
        val safeTitle = title.trim().take(80)
        require(safeTitle.isNotEmpty()) { "O título do marcador é obrigatório." }
        val safeDescription = description.trim().take(300)
        dao.upsertCustomPin(
            CustomPinEntity(
                id = UUID.randomUUID().toString(),
                title = safeTitle,
                description = safeDescription,
                category = category.name,
                mapX = mapX.toDouble().coerceIn(0.0, 1.0),
                mapY = mapY.toDouble().coerceIn(0.0, 1.0),
                found = false,
                createdAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun toggleCustomPinFound(pinId: String, found: Boolean): Result<Unit> = runCatching {
        require(pinId.isNotBlank()) { "ID de pin inválido." }
        dao.updateCustomPinFound(pinId, found)
    }

    suspend fun deleteCustomPin(pinId: String): Result<Unit> = runCatching {
        require(pinId.isNotBlank()) { "ID de pin inválido." }
        dao.deleteCustomPinById(pinId)
    }
}
