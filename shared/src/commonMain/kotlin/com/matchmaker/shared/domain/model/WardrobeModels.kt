package com.matchmaker.shared.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class WardrobeCategory(val label: String) {
    HAIR("Hair"),
    TOP("Top"),
    BOTTOM("Bottom"),
    SHOES("Shoes"),
    ACCESSORY("Accessory")
}

@Serializable
enum class DayOfWeek(val displayName: String) {
    MONDAY("Monday"),
    TUESDAY("Tuesday"),
    WEDNESDAY("Wednesday"),
    THURSDAY("Thursday"),
    FRIDAY("Friday"),
    SATURDAY("Saturday"),
    SUNDAY("Sunday")
}

@Serializable
data class WardrobeItem(
    val id: String,
    val name: String,
    val category: WardrobeCategory,
    val primaryColor: String,
    val colorName: String,
    val secondaryColors: List<String> = emptyList(),
    val imageUrl: String,
    val tags: List<String> = emptyList(),
    val recommendedDays: List<DayOfWeek> = emptyList(),
    val isFavorite: Boolean = false,
    val isTransparentCutout: Boolean = false,
    val notes: String? = null,
    val createdAt: String
)

@Serializable
data class DayColorRule(
    val day: DayOfWeek,
    val colorName: String,
    val hexColors: List<String>,
    val meaning: String
)

@Serializable
data class SavedOutfit(
    val id: String,
    val name: String,
    val hairId: String? = null,
    val topId: String,
    val bottomId: String,
    val shoesId: String,
    val accessoryIds: List<String> = emptyList(),
    val createdAt: String,
    val lastWornDate: String? = null,
    val dayTag: DayOfWeek? = null,
    val isFavorite: Boolean = false
)

@Serializable
data class PlannedOutfit(
    val id: String,
    val date: String, // YYYY-MM-DD
    val time: String? = null,
    val eventTitle: String? = null,
    val location: String? = null,
    val notes: String? = null,
    val outfitId: String? = null,
    val hairId: String? = null,
    val topId: String? = null,
    val bottomId: String? = null,
    val shoesId: String? = null,
    val accessoryIds: List<String> = emptyList(),
    val createdAt: String,
    val isCompleted: Boolean = false
)

@Serializable
data class AppSettings(
    val showDayColorBanner: Boolean = true,
    val hapticsEnabled: Boolean = true,
    val autoShuffleOnOpen: Boolean = false,
    val imageQuality: Float = 0.85f,
    val maxImageDimension: Int = 1080,
    val showCategoryTags: Boolean = true,
    val backgroundRemovalEnabled: Boolean = false,
    val removeBgApiKey: String = "",
    val wardrobeColumns: Int = 2,
    val confirmBeforeDelete: Boolean = true,
    val presetsCleared: Boolean = false
)
