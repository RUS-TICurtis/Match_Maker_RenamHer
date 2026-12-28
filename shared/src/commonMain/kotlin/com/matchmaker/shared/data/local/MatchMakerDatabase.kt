package com.matchmaker.shared.data.local

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.room.ConstructedBy
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "wardrobe_items")
data class WardrobeItemEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val primaryColor: String,
    val colorName: String,
    val secondaryColorsJson: String,
    val imageUrl: String,
    val tagsJson: String,
    val recommendedDaysJson: String,
    val isFavorite: Boolean,
    val isTransparentCutout: Boolean,
    val notes: String?,
    val createdAt: String
)

@Entity(tableName = "saved_outfits")
data class SavedOutfitEntity(
    @PrimaryKey val id: String,
    val name: String,
    val hairId: String?,
    val topId: String,
    val bottomId: String,
    val shoesId: String,
    val accessoryIdsJson: String,
    val createdAt: String,
    val lastWornDate: String?,
    val dayTag: String?,
    val isFavorite: Boolean
)

@Entity(tableName = "planned_outfits")
data class PlannedOutfitEntity(
    @PrimaryKey val id: String,
    val date: String,
    val time: String?,
    val eventTitle: String?,
    val location: String?,
    val notes: String?,
    val outfitId: String?,
    val hairId: String?,
    val topId: String?,
    val bottomId: String?,
    val shoesId: String?,
    val accessoryIdsJson: String,
    val createdAt: String,
    val isCompleted: Boolean
)

@Entity(tableName = "app_settings")
data class AppSettingsEntity(
    @PrimaryKey val id: Int = 1,
    val settingsJson: String
)

@Dao
interface WardrobeDao {
    @Query("SELECT * FROM wardrobe_items ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<WardrobeItemEntity>>

    @Query("SELECT COUNT(*) FROM wardrobe_items")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: WardrobeItemEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<WardrobeItemEntity>)

    @Query("DELETE FROM wardrobe_items WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM wardrobe_items")
    suspend fun clearAll()
}

@Dao
interface OutfitDao {
    @Query("SELECT * FROM saved_outfits ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<SavedOutfitEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(outfit: SavedOutfitEntity)

    @Query("DELETE FROM saved_outfits WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM saved_outfits")
    suspend fun clearAll()
}

@Dao
interface PlannerDao {
    @Query("SELECT * FROM planned_outfits ORDER BY date ASC, time ASC")
    fun observeAll(): Flow<List<PlannedOutfitEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(plan: PlannedOutfitEntity)

    @Query("DELETE FROM planned_outfits WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM planned_outfits")
    suspend fun clearAll()
}

@Dao
interface SettingsDao {
    @Query("SELECT * FROM app_settings WHERE id = 1")
    fun observe(): Flow<AppSettingsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: AppSettingsEntity)

    @Query("DELETE FROM app_settings")
    suspend fun clearAll()
}

@Database(
    entities = [
        WardrobeItemEntity::class,
        SavedOutfitEntity::class,
        PlannedOutfitEntity::class,
        AppSettingsEntity::class
    ],
    version = 1,
    exportSchema = true
)
@ConstructedBy(MatchMakerDatabaseConstructor::class)
abstract class MatchMakerDatabase : RoomDatabase() {
    abstract fun wardrobeDao(): WardrobeDao
    abstract fun outfitDao(): OutfitDao
    abstract fun plannerDao(): PlannerDao
    abstract fun settingsDao(): SettingsDao
}

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object MatchMakerDatabaseConstructor : RoomDatabaseConstructor<MatchMakerDatabase> {
    override fun initialize(): MatchMakerDatabase
}
