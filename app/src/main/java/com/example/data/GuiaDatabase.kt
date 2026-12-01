package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "player_profile")
data class PlayerProfileEntity(
    @PrimaryKey val id: Int = 1,
    val playerName: String,
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "progress_entries")
data class ProgressEntryEntity(
    @PrimaryKey val itemId: String,
    val category: String,
    val completed: Boolean,
    val notes: String = "",
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_pins")
data class CustomPinEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String = "",
    val category: String,
    val mapX: Double,
    val mapY: Double,
    val found: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis()
)

@Dao
interface GuiaDao {
    @Query("SELECT * FROM player_profile WHERE id = 1 LIMIT 1")
    fun observePlayerProfile(): Flow<PlayerProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPlayerProfile(profile: PlayerProfileEntity)

    @Query("DELETE FROM player_profile")
    suspend fun clearPlayerProfile()

    @Query("SELECT * FROM progress_entries")
    fun observeAllProgress(): Flow<List<ProgressEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(entry: ProgressEntryEntity)

    @Query("SELECT * FROM custom_pins ORDER BY createdAtMillis DESC")
    fun observeCustomPins(): Flow<List<CustomPinEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCustomPin(pin: CustomPinEntity)

    @Query("UPDATE custom_pins SET found = :found WHERE id = :pinId")
    suspend fun updateCustomPinFound(pinId: String, found: Boolean)

    @Query("DELETE FROM custom_pins WHERE id = :pinId")
    suspend fun deleteCustomPinById(pinId: String)
}

@Database(
    entities = [
        PlayerProfileEntity::class,
        ProgressEntryEntity::class,
        CustomPinEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class GuiaDatabase : RoomDatabase() {
    abstract fun guiaDao(): GuiaDao

    companion object {
        @Volatile
        private var INSTANCE: GuiaDatabase? = null

        fun getInstance(context: Context): GuiaDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    GuiaDatabase::class.java,
                    "guia_gta_vi.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
