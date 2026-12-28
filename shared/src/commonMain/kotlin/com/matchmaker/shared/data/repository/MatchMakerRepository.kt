package com.matchmaker.shared.data.repository

import com.matchmaker.shared.data.local.AppSettingsEntity
import com.matchmaker.shared.data.local.MatchMakerDatabase
import com.matchmaker.shared.data.local.PlannedOutfitEntity
import com.matchmaker.shared.data.local.SavedOutfitEntity
import com.matchmaker.shared.data.local.WardrobeItemEntity
import com.matchmaker.shared.domain.model.AppSettings
import com.matchmaker.shared.domain.model.DayOfWeek
import com.matchmaker.shared.domain.model.PlannedOutfit
import com.matchmaker.shared.domain.model.SavedOutfit
import com.matchmaker.shared.domain.model.WardrobeCategory
import com.matchmaker.shared.domain.model.WardrobeItem
import com.matchmaker.shared.domain.rules.SeedWardrobeData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class MatchMakerRepository(
    private val db: MatchMakerDatabase
) {
    private val json = Json { ignoreUnknownKeys = true }

    val wardrobeItems: Flow<List<WardrobeItem>> =
        db.wardrobeDao().observeAll().map { list -> list.map { it.toDomain() } }

    val savedOutfits: Flow<List<SavedOutfit>> =
        db.outfitDao().observeAll().map { list -> list.map { it.toDomain() } }

    val plannedOutfits: Flow<List<PlannedOutfit>> =
        db.plannerDao().observeAll().map { list -> list.map { it.toDomain() } }

    val settings: Flow<AppSettings> =
        db.settingsDao().observe().map { entity ->
            entity?.let { json.decodeFromString<AppSettings>(it.settingsJson) } ?: AppSettings()
        }

    suspend fun seedIfEmpty() {
        val currentSettings = settings.first()
        if (!currentSettings.presetsCleared && db.wardrobeDao().count() == 0) {
            db.wardrobeDao().upsertAll(SeedWardrobeData.initialItems.map { it.toEntity() })
        }
    }

    suspend fun clearWardrobeItems() {
        val currentSettings = settings.first()
        db.wardrobeDao().clearAll()
        saveSettings(currentSettings.copy(presetsCleared = true))
    }

    suspend fun loadStarterPresets() {
        val currentSettings = settings.first()
        db.wardrobeDao().upsertAll(SeedWardrobeData.initialItems.map { it.toEntity() })
        saveSettings(currentSettings.copy(presetsCleared = false))
    }

    suspend fun upsertWardrobeItem(item: WardrobeItem) =
        db.wardrobeDao().upsert(item.toEntity())

    suspend fun deleteWardrobeItem(id: String) =
        db.wardrobeDao().deleteById(id)

    suspend fun upsertSavedOutfit(outfit: SavedOutfit) =
        db.outfitDao().upsert(outfit.toEntity())

    suspend fun deleteSavedOutfit(id: String) =
        db.outfitDao().deleteById(id)

    suspend fun upsertPlannedOutfit(plan: PlannedOutfit) =
        db.plannerDao().upsert(plan.toEntity())

    suspend fun deletePlannedOutfit(id: String) =
        db.plannerDao().deleteById(id)

    suspend fun saveSettings(settings: AppSettings) =
        db.settingsDao().upsert(AppSettingsEntity(settingsJson = json.encodeToString(settings)))

    suspend fun clearAllData(restorePresets: Boolean = false) {
        db.wardrobeDao().clearAll()
        db.outfitDao().clearAll()
        db.plannerDao().clearAll()
        db.settingsDao().clearAll()
        saveSettings(AppSettings(presetsCleared = !restorePresets))
        if (restorePresets) {
            seedIfEmpty()
        }
    }

    private fun WardrobeItemEntity.toDomain() = WardrobeItem(
        id = id,
        name = name,
        category = WardrobeCategory.valueOf(category),
        primaryColor = primaryColor,
        colorName = colorName,
        secondaryColors = json.decodeFromString(secondaryColorsJson),
        imageUrl = imageUrl,
        tags = json.decodeFromString(tagsJson),
        recommendedDays = json.decodeFromString<List<String>>(recommendedDaysJson).map(DayOfWeek::valueOf),
        isFavorite = isFavorite,
        isTransparentCutout = isTransparentCutout,
        notes = notes,
        createdAt = createdAt
    )

    private fun WardrobeItem.toEntity() = WardrobeItemEntity(
        id = id,
        name = name,
        category = category.name,
        primaryColor = primaryColor,
        colorName = colorName,
        secondaryColorsJson = json.encodeToString(secondaryColors),
        imageUrl = imageUrl,
        tagsJson = json.encodeToString(tags),
        recommendedDaysJson = json.encodeToString(recommendedDays.map { it.name }),
        isFavorite = isFavorite,
        isTransparentCutout = isTransparentCutout,
        notes = notes,
        createdAt = createdAt
    )

    private fun SavedOutfitEntity.toDomain() = SavedOutfit(
        id = id,
        name = name,
        hairId = hairId,
        topId = topId,
        bottomId = bottomId,
        shoesId = shoesId,
        accessoryIds = json.decodeFromString(accessoryIdsJson),
        createdAt = createdAt,
        lastWornDate = lastWornDate,
        dayTag = dayTag?.let(DayOfWeek::valueOf),
        isFavorite = isFavorite
    )

    private fun SavedOutfit.toEntity() = SavedOutfitEntity(
        id = id,
        name = name,
        hairId = hairId,
        topId = topId,
        bottomId = bottomId,
        shoesId = shoesId,
        accessoryIdsJson = json.encodeToString(accessoryIds),
        createdAt = createdAt,
        lastWornDate = lastWornDate,
        dayTag = dayTag?.name,
        isFavorite = isFavorite
    )

    private fun PlannedOutfitEntity.toDomain() = PlannedOutfit(
        id = id,
        date = date,
        time = time,
        eventTitle = eventTitle,
        location = location,
        notes = notes,
        outfitId = outfitId,
        hairId = hairId,
        topId = topId,
        bottomId = bottomId,
        shoesId = shoesId,
        accessoryIds = json.decodeFromString(accessoryIdsJson),
        createdAt = createdAt,
        isCompleted = isCompleted
    )

    private fun PlannedOutfit.toEntity() = PlannedOutfitEntity(
        id = id,
        date = date,
        time = time,
        eventTitle = eventTitle,
        location = location,
        notes = notes,
        outfitId = outfitId,
        hairId = hairId,
        topId = topId,
        bottomId = bottomId,
        shoesId = shoesId,
        accessoryIdsJson = json.encodeToString(accessoryIds),
        createdAt = createdAt,
        isCompleted = isCompleted
    )
}
