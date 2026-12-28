package com.matchmaker.shared.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matchmaker.shared.data.repository.MatchMakerRepository
import com.matchmaker.shared.domain.model.DayColorRule
import com.matchmaker.shared.domain.model.SavedOutfit
import com.matchmaker.shared.domain.model.WardrobeCategory
import com.matchmaker.shared.domain.model.WardrobeItem
import com.matchmaker.shared.domain.rules.DayColorRules
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlin.random.Random

data class HomeUiState(
    val todayRule: DayColorRule = DayColorRules.getRule(DayColorRules.todayDayOfWeek()),
    val allItems: List<WardrobeItem> = emptyList(),
    val hairItems: List<WardrobeItem> = emptyList(),
    val topItems: List<WardrobeItem> = emptyList(),
    val bottomItems: List<WardrobeItem> = emptyList(),
    val shoesItems: List<WardrobeItem> = emptyList(),
    val selectedHairIndex: Int = 0,
    val selectedTopIndex: Int = 0,
    val selectedBottomIndex: Int = 0,
    val selectedShoesIndex: Int = 0,
    val lockedCategories: Set<WardrobeCategory> = emptySet(),
    val filterByDayPalette: Boolean = false,
    val showDayBanner: Boolean = true,
    val hapticsEnabled: Boolean = true,
    val isLoading: Boolean = true
)

class HomeViewModel(
    private val repository: MatchMakerRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.seedIfEmpty()
            combine(repository.wardrobeItems, repository.settings) { items, settings ->
                Pair(items, settings)
            }.collect { (items, settings) ->
                _uiState.update { state ->
                    applyCategoryLists(
                        state.copy(
                            allItems = items,
                            showDayBanner = settings.showDayColorBanner,
                            hapticsEnabled = settings.hapticsEnabled,
                            isLoading = false
                        )
                    )
                }
            }
        }
    }

    fun toggleDayPaletteFilter() {
        _uiState.update { state ->
            applyCategoryLists(state.copy(filterByDayPalette = !state.filterByDayPalette))
        }
    }

    fun toggleLock(category: WardrobeCategory) {
        _uiState.update { state ->
            val updated = if (category in state.lockedCategories) {
                state.lockedCategories - category
            } else {
                state.lockedCategories + category
            }
            state.copy(lockedCategories = updated)
        }
    }

    fun selectIndex(category: WardrobeCategory, index: Int) {
        _uiState.update { state ->
            if (category in state.lockedCategories) return@update state
            when (category) {
                WardrobeCategory.HAIR -> state.copy(selectedHairIndex = index.coerceIn(0, (state.hairItems.lastIndex).coerceAtLeast(0)))
                WardrobeCategory.TOP -> state.copy(selectedTopIndex = index.coerceIn(0, (state.topItems.lastIndex).coerceAtLeast(0)))
                WardrobeCategory.BOTTOM -> state.copy(selectedBottomIndex = index.coerceIn(0, (state.bottomItems.lastIndex).coerceAtLeast(0)))
                WardrobeCategory.SHOES -> state.copy(selectedShoesIndex = index.coerceIn(0, (state.shoesItems.lastIndex).coerceAtLeast(0)))
                WardrobeCategory.ACCESSORY -> state
            }
        }
    }

    fun shuffleAll() {
        _uiState.update { state ->
            state.copy(
                selectedHairIndex = if (WardrobeCategory.HAIR in state.lockedCategories) state.selectedHairIndex else state.hairItems.indices.randomOrNull() ?: 0,
                selectedTopIndex = if (WardrobeCategory.TOP in state.lockedCategories) state.selectedTopIndex else state.topItems.indices.randomOrNull() ?: 0,
                selectedBottomIndex = if (WardrobeCategory.BOTTOM in state.lockedCategories) state.selectedBottomIndex else state.bottomItems.indices.randomOrNull() ?: 0,
                selectedShoesIndex = if (WardrobeCategory.SHOES in state.lockedCategories) state.selectedShoesIndex else state.shoesItems.indices.randomOrNull() ?: 0
            )
        }
    }

    fun saveCurrentOutfit(name: String) {
        val state = _uiState.value
        val top = state.topItems.getOrNull(state.selectedTopIndex) ?: return
        val bottom = state.bottomItems.getOrNull(state.selectedBottomIndex) ?: return
        val shoes = state.shoesItems.getOrNull(state.selectedShoesIndex) ?: return
        val hair = state.hairItems.getOrNull(state.selectedHairIndex)

        val outfit = SavedOutfit(
            id = "outfit-${Clock.System.now().toEpochMilliseconds()}",
            name = name.ifBlank { "${state.todayRule.day.displayName} Look" },
            hairId = hair?.id,
            topId = top.id,
            bottomId = bottom.id,
            shoesId = shoes.id,
            createdAt = Clock.System.now().toString(),
            dayTag = state.todayRule.day
        )
        viewModelScope.launch { repository.upsertSavedOutfit(outfit) }
    }

    private fun applyCategoryLists(state: HomeUiState): HomeUiState {
        val today = state.todayRule.day
        fun filter(category: WardrobeCategory): List<WardrobeItem> {
            val byCategory = state.allItems.filter { it.category == category }
            if (!state.filterByDayPalette) return byCategory
            val matching = byCategory.filter { today in it.recommendedDays }
            return matching.ifEmpty { byCategory }
        }
        val hair = filter(WardrobeCategory.HAIR)
        val top = filter(WardrobeCategory.TOP)
        val bottom = filter(WardrobeCategory.BOTTOM)
        val shoes = filter(WardrobeCategory.SHOES)
        return state.copy(
            hairItems = hair,
            topItems = top,
            bottomItems = bottom,
            shoesItems = shoes,
            selectedHairIndex = state.selectedHairIndex.coerceIn(0, hair.lastIndex.coerceAtLeast(0)),
            selectedTopIndex = state.selectedTopIndex.coerceIn(0, top.lastIndex.coerceAtLeast(0)),
            selectedBottomIndex = state.selectedBottomIndex.coerceIn(0, bottom.lastIndex.coerceAtLeast(0)),
            selectedShoesIndex = state.selectedShoesIndex.coerceIn(0, shoes.lastIndex.coerceAtLeast(0))
        )
    }

    private fun IntRange.randomOrNull(): Int? =
        if (isEmpty()) null else Random.nextInt(first, last + 1)
}
